package com.degreely.app.view;

import com.degreely.app.controller.UniversityService;
import com.degreely.app.model.Program;
import com.degreely.app.model.University;
import com.degreely.app.util.Icons;
import com.degreely.app.util.Theme;
import com.degreely.app.view.components.chat.CompareDialog;
import com.degreely.app.view.components.chat.CompareDialog.OnCompareSubmit;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.ui.FlatLineBorder;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

/**
 * Minimal, modern SaaS Home / Universities discovery page:
 * - Centered max-width layout container for crisp readability across screen sizes.
 * - Clean Bricolage Grotesque hero typography with streamlined CTAs.
 * - Unified Raycast/Linear-style search & filter toolbar.
 * - Quiet, spacious university cards with subtle hover feedback and zero visual clutter.
 */
public class HomePage extends JPanel {

    private static final Color SUBTLE_BG = Color.decode("#F8FAFC");
    private static final Color BORDER_HOVER = Color.decode("#CBD5E1");
    private static final Color HAIRLINE = Color.decode("#F1F5F9");

    private final UniversityService uniService = UniversityService.getInstance();
    private final Consumer<String> onAskAI;
    private final Runnable onNavigateToAI;
    private final OnCompareSubmit onCompare;

    private JTextField searchField;
    private JComboBox<String> countryCombo;
    private JComboBox<String> levelCombo;
    private JComboBox<String> tuitionCombo;
    private JButton resetBtn;
    private JLabel resultsCountLabel;
    private JPanel universitiesGrid;
    private JPanel paginationHost;
    private JScrollPane scrollPane;
    private JPanel catalogSection;

    private int currentDisplayLimit = 30;
    private static final int PAGE_STEP = 30;

    public HomePage(Consumer<String> onAskAI, Runnable onNavigateToAI) {
        this(onAskAI, onNavigateToAI, null);
    }

    public HomePage(Consumer<String> onAskAI, Runnable onNavigateToAI, OnCompareSubmit onCompare) {
        this.onAskAI = onAskAI;
        this.onNavigateToAI = onNavigateToAI;
        this.onCompare = onCompare;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(Theme.BACKGROUND);

        JPanel column = new JPanel();
        column.setLayout(new BoxLayout(column, BoxLayout.Y_AXIS));
        column.setOpaque(false);

        // 1. Minimal Hero Section
        column.add(createHeroSection());
        column.add(Box.createVerticalStrut(28));

        // 2. Unified Discovery Section
        catalogSection = createCatalogSection();
        column.add(catalogSection);

        ScrollableCenteredPanel viewportContent = new ScrollableCenteredPanel(column);
        scrollPane = new JScrollPane(viewportContent);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Theme.BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(22);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane, BorderLayout.CENTER);
        refreshUniversityList();
    }

    private JPanel createHeroSection() {
        JPanel hero = new JPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setOpaque(false);
        hero.setAlignmentX(Component.LEFT_ALIGNMENT);
        hero.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));
        hero.setBorder(BorderFactory.createEmptyBorder(16, 0, 8, 0));

        // Headline (Bricolage Grotesque)
        JLabel headline = new JLabel("Find your dream university");
        headline.setFont(new Font(Theme.TITLE_FONT_FAMILY, Font.BOLD, 34));
        headline.setForeground(Theme.TEXT);
        headline.setAlignmentX(Component.CENTER_ALIGNMENT);
        headline.setHorizontalAlignment(SwingConstants.CENTER);
        hero.add(headline);
        hero.add(Box.createVerticalStrut(10));

        // Clean single-block subtitle (sans-serif)
        JLabel subtitle = new JLabel(
                "<html><div style='text-align:center; width:540px;'>"
                + "Verified tuition, admission cutoffs, and AI-powered guidance across "
                + uniService.getAll().size() + "+ top global universities."
                + "</div></html>");
        subtitle.setFont(new Font(Theme.BODY_FONT_FAMILY, Font.PLAIN, 15));
        subtitle.setForeground(Theme.TEXT_SECONDARY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        hero.add(subtitle);
        hero.add(Box.createVerticalStrut(20));

        // Minimal CTA Row
        JPanel ctaRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        ctaRow.setOpaque(false);
        ctaRow.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton chatAiBtn = new JButton("Ask Degreely AI", Icons.spark(14, Color.WHITE));
        chatAiBtn.setIconTextGap(8);
        chatAiBtn.setFont(Theme.FONT_BUTTON);
        chatAiBtn.setBackground(Theme.PRIMARY);
        chatAiBtn.setForeground(Color.WHITE);
        chatAiBtn.setFocusPainted(false);
        chatAiBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        chatAiBtn.putClientProperty(FlatClientProperties.BUTTON_TYPE, FlatClientProperties.BUTTON_TYPE_ROUND_RECT);
        chatAiBtn.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        chatAiBtn.addActionListener(e -> {
            if (onNavigateToAI != null) onNavigateToAI.run();
        });

        JButton compareBtn = new JButton("Compare Universities", Icons.scale(14, Theme.TEXT_SECONDARY));
        compareBtn.setIconTextGap(8);
        compareBtn.setFont(Theme.FONT_BUTTON);
        compareBtn.setBackground(Color.WHITE);
        compareBtn.setForeground(Theme.TEXT);
        compareBtn.setFocusPainted(false);
        compareBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        compareBtn.setBorder(BorderFactory.createCompoundBorder(
                new FlatLineBorder(new Insets(1, 1, 1, 1), Theme.BORDER, 1, 8),
                BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));
        compareBtn.addActionListener(e -> openCompareModal());

        ctaRow.add(chatAiBtn);
        ctaRow.add(compareBtn);
        hero.add(ctaRow);
        hero.add(Box.createVerticalStrut(18));

        // Quiet inline metadata strip
        int destinations = Math.max(1, uniService.getUniqueCountries().size() - 1);
        JLabel metaStrip = new JLabel(
                uniService.getAll().size() + " Universities   •   "
                + destinations + "+ Destinations   •   $0 Tuition Options in Europe");
        metaStrip.setFont(Theme.FONT_SMALL);
        metaStrip.setForeground(Theme.TEXT_MUTED);
        metaStrip.setAlignmentX(Component.CENTER_ALIGNMENT);
        hero.add(metaStrip);

        return hero;
    }

    private JPanel createCatalogSection() {
        JPanel section = new JPanel();
        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setOpaque(false);
        section.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Unified Search & Filter Bar
        JPanel filterBar = createFilterBar();
        section.add(filterBar);
        section.add(Box.createVerticalStrut(20));

        // Clean Section Header Row
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        headerPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));

        JLabel secTitle = new JLabel("Universities");
        secTitle.setFont(new Font(Theme.TITLE_FONT_FAMILY, Font.BOLD, 19));
        secTitle.setForeground(Theme.TEXT);
        headerPanel.add(secTitle, BorderLayout.WEST);

        resultsCountLabel = new JLabel(uniService.getAll().size() + " results");
        resultsCountLabel.setFont(Theme.FONT_SMALL);
        resultsCountLabel.setForeground(Theme.TEXT_MUTED);
        headerPanel.add(resultsCountLabel, BorderLayout.EAST);

        section.add(headerPanel);
        section.add(Box.createVerticalStrut(12));

        // 1-by-1 Vertical Cards Stack
        universitiesGrid = new JPanel();
        universitiesGrid.setLayout(new BoxLayout(universitiesGrid, BoxLayout.Y_AXIS));
        universitiesGrid.setOpaque(false);
        universitiesGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        section.add(universitiesGrid);

        // Dedicated Pagination Host below cards
        paginationHost = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 16));
        paginationHost.setOpaque(false);
        paginationHost.setAlignmentX(Component.LEFT_ALIGNMENT);
        paginationHost.setMaximumSize(new Dimension(Integer.MAX_VALUE, 72));
        section.add(paginationHost);

        return section;
    }

    private JPanel createFilterBar() {
        JPanel bar = new JPanel(new BorderLayout(8, 0));
        bar.setBackground(Color.WHITE);
        bar.putClientProperty(FlatClientProperties.STYLE, "arc: 12; background: #FFFFFF;");
        bar.setBorder(BorderFactory.createCompoundBorder(
                new FlatLineBorder(new Insets(1, 1, 1, 1), Theme.BORDER, 1, 12),
                BorderFactory.createEmptyBorder(6, 12, 6, 8)
        ));
        bar.setAlignmentX(Component.LEFT_ALIGNMENT);
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));

        // Expandable borderless search field
        searchField = new JTextField();
        searchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search universities, cities, or programs...");
        searchField.putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, Icons.search(15, Theme.TEXT_MUTED));
        searchField.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        searchField.putClientProperty(FlatClientProperties.STYLE, "borderWidth: 0; focusWidth: 0; background: #FFFFFF;");
        searchField.setFont(Theme.FONT_BODY);
        searchField.setPreferredSize(new Dimension(220, 34));
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { onFilterChanged(); }
            @Override public void removeUpdate(DocumentEvent e) { onFilterChanged(); }
            @Override public void changedUpdate(DocumentEvent e) { onFilterChanged(); }
        });
        bar.add(searchField, BorderLayout.CENTER);

        // Right-aligned Compact Filter Dropdowns
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        controls.setOpaque(false);

        JPanel divider = new JPanel();
        divider.setBackground(Theme.BORDER);
        divider.setPreferredSize(new Dimension(1, 22));
        controls.add(divider);

        List<String> countries = uniService.getUniqueCountries();
        countryCombo = new JComboBox<>(countries.toArray(new String[0]));
        styleComboBox(countryCombo, 138);
        countryCombo.addActionListener(e -> onFilterChanged());
        controls.add(countryCombo);

        levelCombo = new JComboBox<>(new String[]{
                "All Levels", "Bachelor", "Master", "PhD"
        });
        styleComboBox(levelCombo, 102);
        levelCombo.addActionListener(e -> onFilterChanged());
        controls.add(levelCombo);

        tuitionCombo = new JComboBox<>(new String[]{
                "Any Tuition", "Tuition-Free (< $2k)", "Under $35,000/yr", "Under $60,000/yr"
        });
        styleComboBox(tuitionCombo, 134);
        tuitionCombo.addActionListener(e -> onFilterChanged());
        controls.add(tuitionCombo);

        resetBtn = new JButton("Reset");
        resetBtn.setFont(Theme.FONT_SMALL);
        resetBtn.setForeground(Theme.TEXT_SECONDARY);
        resetBtn.setBorderPainted(false);
        resetBtn.setContentAreaFilled(false);
        resetBtn.setFocusPainted(false);
        resetBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        resetBtn.setVisible(false);
        resetBtn.addActionListener(e -> resetFilters());
        controls.add(resetBtn);

        bar.add(controls, BorderLayout.EAST);
        return bar;
    }

    private void onFilterChanged() {
        currentDisplayLimit = PAGE_STEP;
        updateResetVisibility();
        refreshUniversityList();
    }

    private void resetFilters() {
        searchField.setText("");
        countryCombo.setSelectedIndex(0);
        levelCombo.setSelectedIndex(0);
        tuitionCombo.setSelectedIndex(0);
        currentDisplayLimit = PAGE_STEP;
        updateResetVisibility();
        refreshUniversityList();
    }

    private void updateResetVisibility() {
        if (resetBtn == null) return;
        boolean hasFilter = (searchField != null && !searchField.getText().trim().isEmpty())
                || (countryCombo != null && countryCombo.getSelectedIndex() > 0)
                || (levelCombo != null && levelCombo.getSelectedIndex() > 0)
                || (tuitionCombo != null && tuitionCombo.getSelectedIndex() > 0);
        resetBtn.setVisible(hasFilter);
    }

    private void openCompareModal() {
        Frame frame = (Frame) SwingUtilities.getWindowAncestor(this);
        CompareDialog dialog = new CompareDialog(frame, (selectedUnis, program, degree) -> {
            if (onCompare != null) {
                onCompare.onSubmit(selectedUnis, program, degree);
            } else if (onAskAI != null) {
                StringBuilder names = new StringBuilder();
                for (int i = 0; i < selectedUnis.size(); i++) {
                    if (i == selectedUnis.size() - 1 && i > 0) names.append(" and ");
                    else if (i > 0) names.append(", ");
                    names.append(selectedUnis.get(i).getName());
                }
                String prompt = "Please compare " + names + " side-by-side for " + degree + " in " + program + " in a detailed comparison table.";
                onAskAI.accept(prompt);
            }
        });
        dialog.setVisible(true);
    }

    private void styleComboBox(JComboBox<String> combo, int width) {
        combo.setFont(Theme.FONT_SMALL);
        combo.setForeground(Theme.TEXT);
        combo.setPreferredSize(new Dimension(width, 32));
        combo.setBackground(SUBTLE_BG);
        combo.putClientProperty(FlatClientProperties.STYLE, "arc: 8;");
        combo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void refreshUniversityList() {
        String keyword = searchField != null ? searchField.getText().trim() : "";
        String country = countryCombo != null ? (String) countryCombo.getSelectedItem() : "All Countries";
        String level = levelCombo != null ? (String) levelCombo.getSelectedItem() : "All Levels";

        double maxTuition = 0;
        if (tuitionCombo != null) {
            String selectedTuition = (String) tuitionCombo.getSelectedItem();
            if ("Tuition-Free (< $2k)".equals(selectedTuition)) {
                maxTuition = 2000;
            } else if ("Under $35,000/yr".equals(selectedTuition)) {
                maxTuition = 35000;
            } else if ("Under $60,000/yr".equals(selectedTuition)) {
                maxTuition = 60000;
            }
        }

        List<University> list = uniService.filter(keyword, country, level, maxTuition, 0);

        universitiesGrid.removeAll();
        paginationHost.removeAll();

        if (list.isEmpty()) {
            universitiesGrid.add(createEmptyState());
        } else {
            int countToShow = Math.min(currentDisplayLimit, list.size());
            for (int i = 0; i < countToShow; i++) {
                universitiesGrid.add(createUniversityCard(list.get(i)));
                if (i < countToShow - 1) {
                    universitiesGrid.add(Box.createVerticalStrut(10));
                }
            }

            if (list.size() > countToShow) {
                JButton loadMoreBtn = new JButton(
                        "Show more (" + (list.size() - countToShow) + " remaining)",
                        Icons.arrowDown(14, Theme.TEXT_SECONDARY));
                loadMoreBtn.setIconTextGap(8);
                loadMoreBtn.setHorizontalTextPosition(SwingConstants.LEFT);
                loadMoreBtn.setFont(Theme.FONT_BUTTON);
                loadMoreBtn.setForeground(Theme.TEXT);
                loadMoreBtn.setBackground(Color.WHITE);
                loadMoreBtn.setFocusPainted(false);
                loadMoreBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                loadMoreBtn.setBorder(BorderFactory.createCompoundBorder(
                        new FlatLineBorder(new Insets(1, 1, 1, 1), Theme.BORDER, 1, 8),
                        BorderFactory.createEmptyBorder(8, 22, 8, 22)
                ));
                loadMoreBtn.addActionListener(e -> {
                    currentDisplayLimit += PAGE_STEP;
                    refreshUniversityList();
                });
                paginationHost.add(loadMoreBtn);
            }

            if (resultsCountLabel != null) {
                resultsCountLabel.setText("Showing " + countToShow + " of " + list.size());
            }
        }

        if (list.isEmpty() && resultsCountLabel != null) {
            resultsCountLabel.setText("0 results");
        }

        universitiesGrid.revalidate();
        universitiesGrid.repaint();
        paginationHost.revalidate();
        paginationHost.repaint();
        if (catalogSection != null) {
            catalogSection.revalidate();
            catalogSection.repaint();
        }
        revalidate();
        repaint();
    }

    private JPanel createEmptyState() {
        JPanel empty = new JPanel();
        empty.setLayout(new BoxLayout(empty, BoxLayout.Y_AXIS));
        empty.setBackground(Color.WHITE);
        empty.setAlignmentX(Component.LEFT_ALIGNMENT);
        empty.setMaximumSize(new Dimension(Integer.MAX_VALUE, 240));
        empty.setBorder(BorderFactory.createCompoundBorder(
                new FlatLineBorder(new Insets(1, 1, 1, 1), Theme.BORDER, 1, 12),
                BorderFactory.createEmptyBorder(36, 24, 36, 24)
        ));

        JLabel icon = new JLabel(Icons.search(24, Theme.TEXT_MUTED));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("No matching universities found");
        title.setFont(new Font(Theme.TITLE_FONT_FAMILY, Font.BOLD, 16));
        title.setForeground(Theme.TEXT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel desc = new JLabel("Try broadening your search keyword or resetting active filters.");
        desc.setFont(Theme.FONT_BODY);
        desc.setForeground(Theme.TEXT_MUTED);
        desc.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton clearBtn = new JButton("Clear filters");
        clearBtn.setFont(Theme.FONT_BUTTON);
        clearBtn.setForeground(Theme.PRIMARY);
        clearBtn.setBackground(Theme.PRIMARY_LIGHT);
        clearBtn.setFocusPainted(false);
        clearBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clearBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        clearBtn.setBorder(BorderFactory.createCompoundBorder(
                new FlatLineBorder(new Insets(1, 1, 1, 1), Theme.PRIMARY_BORDER, 1, 8),
                BorderFactory.createEmptyBorder(6, 16, 6, 16)
        ));
        clearBtn.addActionListener(e -> resetFilters());

        empty.add(icon);
        empty.add(Box.createVerticalStrut(10));
        empty.add(title);
        empty.add(Box.createVerticalStrut(4));
        empty.add(desc);
        empty.add(Box.createVerticalStrut(14));
        empty.add(clearBtn);
        return empty;
    }

    /**
     * Minimal, modern university card with subtle hover polish and clean information hierarchy.
     */
    private JPanel createUniversityCard(University u) {
        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(Color.WHITE);
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setBorder(BorderFactory.createCompoundBorder(
                new FlatLineBorder(new Insets(1, 1, 1, 1), Theme.BORDER, 1, 12),
                BorderFactory.createEmptyBorder(16, 20, 14, 20)
        ));

        // Subtle hover state for modern SaaS feel
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBackground(Color.decode("#FCFCFD"));
                card.setBorder(BorderFactory.createCompoundBorder(
                        new FlatLineBorder(new Insets(1, 1, 1, 1), BORDER_HOVER, 1, 12),
                        BorderFactory.createEmptyBorder(16, 20, 14, 20)
                ));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(Color.WHITE);
                card.setBorder(BorderFactory.createCompoundBorder(
                        new FlatLineBorder(new Insets(1, 1, 1, 1), Theme.BORDER, 1, 12),
                        BorderFactory.createEmptyBorder(16, 20, 14, 20)
                ));
            }
        });

        // 1. Top Row: Title + Rank + Location on Left, Tuition + Ask AI on Right
        JPanel topRow = new JPanel(new BorderLayout(16, 0));
        topRow.setOpaque(false);

        JPanel leftInfo = new JPanel();
        leftInfo.setLayout(new BoxLayout(leftInfo, BoxLayout.Y_AXIS));
        leftInfo.setOpaque(false);

        JPanel titleLine = new JPanel(new BorderLayout(8, 0));
        titleLine.setOpaque(false);
        titleLine.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel rankPill = new JLabel("#" + u.getRanking());
        rankPill.setFont(new Font(Theme.BODY_FONT_FAMILY, Font.BOLD, 11));
        rankPill.setForeground(u.getRanking() <= 20 ? Theme.PRIMARY : Theme.TEXT_SECONDARY);
        rankPill.setOpaque(true);
        rankPill.setBackground(u.getRanking() <= 20 ? Theme.PRIMARY_LIGHT : SUBTLE_BG);
        rankPill.setBorder(BorderFactory.createEmptyBorder(2, 7, 2, 7));

        JPanel rankWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        rankWrap.setOpaque(false);
        rankWrap.add(rankPill);

        JLabel nameLabel = new JLabel(u.getName());
        nameLabel.setFont(new Font(Theme.TITLE_FONT_FAMILY, Font.BOLD, 17));
        nameLabel.setForeground(Theme.TEXT);

        titleLine.add(rankWrap, BorderLayout.WEST);
        titleLine.add(nameLabel, BorderLayout.CENTER);

        JPanel locationLine = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        locationLine.setOpaque(false);
        locationLine.setAlignmentX(Component.LEFT_ALIGNMENT);
        locationLine.setBorder(BorderFactory.createEmptyBorder(4, 2, 0, 0));

        JLabel pinIcon = new JLabel(Icons.mapPin(12, Theme.TEXT_MUTED));
        String locText = (u.getCity() != null && !u.getCity().isBlank())
                ? u.getCity() + ", " + u.getCountry()
                : u.getCountry();
        JLabel locationLabel = new JLabel(locText);
        locationLabel.setFont(Theme.FONT_SMALL);
        locationLabel.setForeground(Theme.TEXT_MUTED);
        locationLine.add(pinIcon);
        locationLine.add(locationLabel);

        leftInfo.add(titleLine);
        leftInfo.add(locationLine);
        topRow.add(leftInfo, BorderLayout.CENTER);

        // Right Action Cluster: Clean Tuition + Minimal Ask AI Button
        JPanel rightCluster = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 2));
        rightCluster.setOpaque(false);

        if (u.getTuitionPerYear() == 0) {
            JLabel freePill = new JLabel("Tuition-Free");
            freePill.setFont(new Font(Theme.BODY_FONT_FAMILY, Font.BOLD, 12));
            freePill.setForeground(Theme.GREEN_TEXT);
            freePill.setOpaque(true);
            freePill.setBackground(Theme.GREEN_BG);
            freePill.setBorder(BorderFactory.createEmptyBorder(3, 9, 3, 9));
            rightCluster.add(freePill);
        } else {
            JPanel tuitionWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 2, 0));
            tuitionWrap.setOpaque(false);
            JLabel amountLbl = new JLabel("$" + NumberFormat.getNumberInstance(Locale.US).format((int) u.getTuitionPerYear()));
            amountLbl.setFont(new Font(Theme.BODY_FONT_FAMILY, Font.BOLD, 14));
            amountLbl.setForeground(Theme.TEXT);
            JLabel perYrLbl = new JLabel("/ yr");
            perYrLbl.setFont(Theme.FONT_SMALL);
            perYrLbl.setForeground(Theme.TEXT_MUTED);
            tuitionWrap.add(amountLbl);
            tuitionWrap.add(perYrLbl);
            rightCluster.add(tuitionWrap);
        }

        JButton askAiBtn = new JButton("Ask AI", Icons.spark(13, Theme.PRIMARY));
        askAiBtn.setIconTextGap(6);
        askAiBtn.setFont(new Font(Theme.BODY_FONT_FAMILY, Font.BOLD, 12));
        askAiBtn.setForeground(Theme.PRIMARY);
        askAiBtn.setBackground(Theme.PRIMARY_LIGHT);
        askAiBtn.setFocusPainted(false);
        askAiBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        askAiBtn.setBorder(BorderFactory.createCompoundBorder(
                new FlatLineBorder(new Insets(1, 1, 1, 1), Theme.PRIMARY_BORDER, 1, 8),
                BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
        askAiBtn.addActionListener(e -> {
            String prompt = "Tell me all about admission requirements, scholarships, deadlines, and cost of attendance for "
                    + u.getName() + " in " + u.getCountry() + ".";
            if (onAskAI != null) {
                onAskAI.accept(prompt);
            }
        });

        rightCluster.add(askAiBtn);
        topRow.add(rightCluster, BorderLayout.EAST);

        card.add(topRow, BorderLayout.NORTH);

        // 2. Bottom Row: Quiet Metrics on Left, Clean Program Pills on Right
        JPanel bottomRow = new JPanel(new BorderLayout(12, 0));
        bottomRow.setOpaque(false);
        bottomRow.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, HAIRLINE),
                BorderFactory.createEmptyBorder(10, 0, 0, 0)
        ));

        JPanel metricsRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
        metricsRow.setOpaque(false);
        metricsRow.add(createMetricTag("GPA", String.format(Locale.US, "%.1f+", u.getMinGpa())));
        metricsRow.add(createMetricTag("IELTS", String.format(Locale.US, "%.1f", u.getMinIelts())));
        metricsRow.add(createMetricTag("Acceptance", u.getAcceptanceRate() + "%"));

        JPanel progRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        progRow.setOpaque(false);
        int maxPrograms = Math.min(2, u.getPrograms().size());
        for (int i = 0; i < maxPrograms; i++) {
            Program p = u.getPrograms().get(i);
            String pName = p.getName();
            if (pName.length() > 19) {
                pName = pName.substring(0, 17) + "...";
            }
            JLabel progTag = new JLabel(pName + " • " + p.getLevel());
            progTag.setFont(new Font(Theme.BODY_FONT_FAMILY, Font.PLAIN, 11));
            progTag.setForeground(Theme.TEXT_SECONDARY);
            progTag.setOpaque(true);
            progTag.setBackground(SUBTLE_BG);
            progTag.setBorder(BorderFactory.createCompoundBorder(
                    new FlatLineBorder(new Insets(1, 1, 1, 1), Theme.BORDER, 1, 6),
                    BorderFactory.createEmptyBorder(2, 8, 2, 8)
            ));
            progRow.add(progTag);
        }
        if (u.getPrograms().size() > 2) {
            JLabel moreTag = new JLabel("+" + (u.getPrograms().size() - 2));
            moreTag.setFont(new Font(Theme.BODY_FONT_FAMILY, Font.PLAIN, 11));
            moreTag.setForeground(Theme.TEXT_MUTED);
            progRow.add(moreTag);
        }

        bottomRow.add(metricsRow, BorderLayout.WEST);
        bottomRow.add(progRow, BorderLayout.EAST);

        card.add(bottomRow, BorderLayout.CENTER);

        // Lock maximum height so BoxLayout never stretches cards vertically
        Dimension pref = card.getPreferredSize();
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, pref.height));

        return card;
    }

    private JPanel createMetricTag(String label, String value) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        p.setOpaque(false);

        JLabel l = new JLabel(label);
        l.setFont(Theme.FONT_SMALL);
        l.setForeground(Theme.TEXT_MUTED);

        JLabel v = new JLabel(value);
        v.setFont(new Font(Theme.BODY_FONT_FAMILY, Font.BOLD, 12));
        v.setForeground(Theme.TEXT);

        p.add(l);
        p.add(v);
        return p;
    }

    /**
     * Scrollable viewport wrapper that centers content horizontally up to 1020px max-width
     * while gracefully shrinking on smaller windows.
     */
    private static class ScrollableCenteredPanel extends JPanel implements Scrollable {
        private static final int MAX_CONTENT_WIDTH = 1020;
        private static final int HORIZONTAL_PADDING = 32;
        private static final int VERTICAL_PADDING_TOP = 24;
        private static final int VERTICAL_PADDING_BOTTOM = 48;

        private final Component content;

        public ScrollableCenteredPanel(Component content) {
            this.content = content;
            setLayout(null);
            setOpaque(false);
            add(content);
        }

        @Override
        public void doLayout() {
            int availW = getWidth();
            int targetW = Math.min(Math.max(availW - HORIZONTAL_PADDING * 2, 320), MAX_CONTENT_WIDTH);
            int x = Math.max(HORIZONTAL_PADDING, (availW - targetW) / 2);

            // Let child compute height against targetW
            content.setSize(targetW, Short.MAX_VALUE);
            int prefH = content.getPreferredSize().height;
            content.setBounds(x, VERTICAL_PADDING_TOP, targetW, prefH);
        }

        @Override
        public Dimension getPreferredSize() {
            int parentW = (getParent() != null && getParent().getWidth() > 0) ? getParent().getWidth() : 960;
            int targetW = Math.min(Math.max(parentW - HORIZONTAL_PADDING * 2, 320), MAX_CONTENT_WIDTH);
            content.setSize(targetW, Short.MAX_VALUE);
            int prefH = content.getPreferredSize().height;
            return new Dimension(parentW, prefH + VERTICAL_PADDING_TOP + VERTICAL_PADDING_BOTTOM);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 22;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 90;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }
}
