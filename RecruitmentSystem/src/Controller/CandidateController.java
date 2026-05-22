package controller;

import model.CandidateModel;
import model.CandidateDAO;
import view.MainView;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class CandidateController {
    private CandidateDAO dao;
    private MainView view;
    
    public CandidateController(MainView view) {
        this.view = view;
        this.dao = new CandidateDAO();
        this.view.setController(this);
        initController();
        refreshTable();
    }
    
    private void initController() {
        view.getBtnAdd().addActionListener(e -> addCandidate());
        view.getBtnUpdate().addActionListener(e -> updateCandidate());
        view.getBtnDelete().addActionListener(e -> deleteCandidate());
        view.getBtnClear().addActionListener(e -> view.clearForm());
        
        view.getTableCandidates().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedCandidateToForm();
            }
        });
    }
    
    private void addCandidate() {
        try {
            String name = view.getTxtName().getText().trim();
            String path = (String) view.getCmbPath().getSelectedItem();
            
            if (name.isEmpty()) {
                view.showMessage("Nama tidak boleh kosong!", "Validasi Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double writingScore = validateScore(view.getTxtWriting().getText(), "Writing");
            if (writingScore == -1) return;
            
            double codingScore = validateScore(view.getTxtCoding().getText(), "Coding");
            if (codingScore == -1) return;
            
            double interviewScore = validateScore(view.getTxtInterview().getText(), "Interview");
            if (interviewScore == -1) return;
            
            CandidateModel candidate = new CandidateModel(name, path, writingScore, codingScore, interviewScore);
            
            if (dao.addCandidate(candidate)) {
                refreshTable();
                view.clearForm();
                view.showMessage("Kandidat berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } else {
                view.showMessage("Gagal menambahkan kandidat!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            view.showMessage("Terjadi error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void updateCandidate() {
        int selectedRow = view.getTableCandidates().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Pilih kandidat yang akan diupdate!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Ambil ID dari baris yang dipilih (kolom ke-0 adalah ID)
        int selectedId = (int) view.getTableModel().getValueAt(selectedRow, 0);
        
        try {
            String name = view.getTxtName().getText().trim();
            String path = (String) view.getCmbPath().getSelectedItem();
            
            if (name.isEmpty()) {
                view.showMessage("Nama tidak boleh kosong!", "Validasi Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double writingScore = validateScore(view.getTxtWriting().getText(), "Writing");
            if (writingScore == -1) return;
            
            double codingScore = validateScore(view.getTxtCoding().getText(), "Coding");
            if (codingScore == -1) return;
            
            double interviewScore = validateScore(view.getTxtInterview().getText(), "Interview");
            if (interviewScore == -1) return;
            
            CandidateModel candidate = new CandidateModel(name, path, writingScore, codingScore, interviewScore);
            
            if (dao.updateCandidate(selectedId, candidate)) {
                refreshTable();
                view.clearForm();
                view.showMessage("Kandidat berhasil diupdate!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } else {
                view.showMessage("Gagal mengupdate kandidat!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            view.showMessage("Terjadi error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void deleteCandidate() {
        int selectedRow = view.getTableCandidates().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Pilih kandidat yang akan dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Ambil ID dari baris yang dipilih (kolom ke-0 adalah ID)
        int selectedId = (int) view.getTableModel().getValueAt(selectedRow, 0);
        
        int confirm = JOptionPane.showConfirmDialog(view, 
            "Apakah Anda yakin ingin menghapus kandidat ini?", 
            "Konfirmasi Hapus", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.deleteCandidate(selectedId)) {
                refreshTable();
                view.clearForm();
                view.showMessage("Kandidat berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            } else {
                view.showMessage("Gagal menghapus kandidat!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private double validateScore(String scoreText, String fieldName) {
        try {
            if (scoreText == null || scoreText.trim().isEmpty()) {
                view.showMessage(fieldName + " tidak boleh kosong!", "Validasi Error", JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            
            double score = Double.parseDouble(scoreText.trim());
            if (score < 0 || score > 100) {
                view.showMessage(fieldName + " harus antara 0-100!", "Validasi Error", JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            return score;
        } catch (NumberFormatException e) {
            view.showMessage(fieldName + " harus berupa angka!", "Validasi Error", JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }
    
    public void refreshTable() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0); // Kosongkan tabel
        
        List<CandidateModel> candidates = dao.getAllCandidates();
        for (CandidateModel candidate : candidates) {
            model.addRow(new Object[]{
                candidate.getId(),                    // Kolom 0: ID
                candidate.getName(),                  // Kolom 1: Nama
                candidate.getPath(),                  // Kolom 2: Path/Posisi
                candidate.getWritingScore(),          // Kolom 3: Writing
                candidate.getCodingScore(),           // Kolom 4: Coding
                candidate.getInterviewScore(),        // Kolom 5: Interview
                String.format("%.2f", candidate.getFinalScore()), // Kolom 6: Score/Nilai Akhir
                candidate.getStatus()                 // Kolom 7: Status (DITERIMA/TIDAK DITERIMA)
            });
        }
    }
    
    private void loadSelectedCandidateToForm() {
        int selectedRow = view.getTableCandidates().getSelectedRow();
        if (selectedRow != -1) {
            // Ambil ID dari kolom pertama (ID)
            int selectedId = (int) view.getTableModel().getValueAt(selectedRow, 0);
            CandidateModel candidate = dao.getCandidateById(selectedId);
            if (candidate != null) {
                view.getTxtName().setText(candidate.getName());
                view.getCmbPath().setSelectedItem(candidate.getPath());
                view.getTxtWriting().setText(String.valueOf((int)candidate.getWritingScore()));
                view.getTxtCoding().setText(String.valueOf((int)candidate.getCodingScore()));
                view.getTxtInterview().setText(String.valueOf((int)candidate.getInterviewScore()));
            }
        }
    }
}