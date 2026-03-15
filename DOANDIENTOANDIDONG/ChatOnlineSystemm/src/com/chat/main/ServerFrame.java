
package com.chat.main;
import javax.swing.RowFilter;
import java.io.*;
import java.net.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
// Danh sách quản lý tất cả các máy khách đang kết nối
public class ServerFrame extends javax.swing.JFrame {
    // 2. Khai báo danh sáents = new java.util.ArrayList<>();ch các client đang kết nối
    private List<ClientHandler> clients = new ArrayList<>();
    private ServerSocket serverSocket;
  public void broadcastMessage(String message) {
    // Duyệt qua danh sách tất cả các máy khách đang kết nối
    for (ClientHandler client : clients) {
        // Gửi tin nhắn đến từng máy một
        client.sendMessage(message);
    }
}
    public ServerFrame() {
       initComponents(); //tạo giao diện
       loadUserTable(); // Chức năng Tìm kiếm/Hiển thị (Read)
    }
private void loadUserTable() {
DefaultTableModel model = (DefaultTableModel) tblUsers.getModel();
    model.setRowCount(0); // Dòng này cực quan trọng: Xóa sạch bảng cũ trước khi nạp
    Connection conn = DBConnection.getConnection();
    if (conn != null) {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT username, fullname FROM Users");
            while (rs.next()) {
                model.addRow(new Object[]{rs.getString(1), rs.getString(2)});
            }
        } catch (SQLException e) {
        }
    } else {
        jTextAreaLog.append("Không thể kết nối Database. Hãy kiểm tra lại SQL Server!\n");
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextAreaLog = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();
        btnStart = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 255, 204));

        jTextAreaLog.setBackground(new java.awt.Color(255, 248, 222));
        jTextAreaLog.setColumns(20);
        jTextAreaLog.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jTextAreaLog.setForeground(new java.awt.Color(0, 239, 195));
        jTextAreaLog.setLineWrap(true);
        jTextAreaLog.setRows(5);
        jTextAreaLog.setWrapStyleWord(true);
        jScrollPane1.setViewportView(jTextAreaLog);

        tblUsers.setBackground(new java.awt.Color(255, 229, 211));
        tblUsers.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblUsers.setForeground(new java.awt.Color(0, 153, 255));
        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Username", "Fullname"
            }
        ));
        jScrollPane2.setViewportView(tblUsers);

        btnStart.setBackground(new java.awt.Color(255, 229, 181));
        btnStart.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnStart.setForeground(new java.awt.Color(245, 100, 100));
        btnStart.setText("Start Server");
        btnStart.setName("btnStart"); // NOI18N
        btnStart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStartActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(255, 229, 181));
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(146, 82, 254));
        btnDelete.setText("Xóa User");
        btnDelete.setName("btnDelete"); // NOI18N
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        txtSearch.setBackground(new java.awt.Color(216, 237, 251));
        txtSearch.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btnSearch.setBackground(new java.awt.Color(255, 255, 204));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSearch.setText("Tìm kiếm");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnDelete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnStart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 115, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(btnStart)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addContainerGap(110, Short.MAX_VALUE))
            .addComponent(jScrollPane1)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnStartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStartActionPerformed
    new Thread(new Runnable() {
        @Override
        public void run() {
            try {
                java.net.ServerSocket serverSocket = new java.net.ServerSocket(1234);
                jTextAreaLog.append("Server đã mở cổng 1234, chờ khách...\n");
                
                while (true) {
                    java.net.Socket s = serverSocket.accept(); // Chờ một máy khách kết nối
                    ClientHandler handler = new ClientHandler(s);
                    clients.add(handler); // THÊM KHÁCH VÀO DANH SÁCH
                    new Thread(handler).start(); // Chạy luồng riêng cho khách đó
                }
            } catch (IOException e) {}
        }
    }).start();
    }//GEN-LAST:event_btnStartActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
      // Chức năng XÓA (Delete)
        int row = tblUsers.getSelectedRow();
        if (row != -1) {
            String user = tblUsers.getValueAt(row, 0).toString();
            try (Connection conn = DBConnection.getConnection()) {
                PreparedStatement ps = conn.prepareStatement("DELETE FROM Users WHERE username=?");
                ps.setString(1, user);
                ps.executeUpdate();
                loadUserTable();
            } catch (Exception e) {}
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
   String keyword = txtSearch.getText().trim(); // Lấy từ khóa và xóa khoảng trắng thừa
    DefaultTableModel model = (DefaultTableModel) tblUsers.getModel();
    TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
    tblUsers.setRowSorter(sorter); // Kết nối bộ lọc với bảng của bạn
    
    if (keyword.length() == 0) {
        sorter.setRowFilter(null); // Hiện lại toàn bộ danh sách nếu ô tìm kiếm trống
    } else {
        // Lọc không phân biệt hoa thường (?i) theo cột Username (cột 0)
        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + keyword, 0));
    }
    }//GEN-LAST:event_btnSearchActionPerformed

// Lớp xử lý tin nhắn (Inner Class)
class ClientHandler implements Runnable {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out; // Biến này cực kỳ quan trọng
    public String username;

    public ClientHandler(Socket socket) {
        try {
            this.socket = socket;
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new PrintWriter(socket.getOutputStream(), true); // Khởi tạo out
        } catch (IOException e) {}
    }

    // ĐÂY LÀ VỊ TRÍ ĐÚNG CỦA HÀM SENDMESSAGE
    public void sendMessage(String msg) {
        if (out != null) {
            out.println(msg);
        }
    }
    
    @Override
public void run() {
    try {
        String input;
        while ((input = in.readLine()) != null) {
            if (input.startsWith("JOIN:")) {
                String name = input.substring(5);
                this.username = name; 
                broadcastMessage("[HỆ THỐNG]: " + name + " đã tham gia.");
                
                // Gửi danh sách người cũ cho người mới
                for (ClientHandler client : clients) {
                    if (client.username != null) {
                        this.sendMessage("[HỆ THỐNG]: " + client.username + " đã tham gia.");
                    }
                }
            } else {
                broadcastMessage(input);
            }
            jTextAreaLog.append("Nhận được: " + input + "\n");
        }
    } catch (Exception e) {
        clients.remove(this);
    }
} // KẾT THÚC HÀM RUN
} 
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(() -> new ServerFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnStart;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextAreaLog;
    private javax.swing.JTable tblUsers;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
