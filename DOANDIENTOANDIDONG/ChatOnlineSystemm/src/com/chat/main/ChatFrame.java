
package com.chat.main;
import java.io.*;
import java.net.*;
import javax.swing.*;
public class ChatFrame extends javax.swing.JFrame {
    private String username; // Thêm biến lưu tên người dùng
private javax.swing.DefaultListModel<String> modelOnline = new javax.swing.DefaultListModel<>();    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ChatFrame.class.getName());
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
 
    
    public ChatFrame() {
    initComponents();
    txtOnlineList.setModel(modelOnline); // Gán bộ lọc dữ liệu cho cột trắng
    txtChatContent.setText(""); // Xóa lỗi false
    
    // Hiện bảng hỏi tên người dùng
    username = javax.swing.JOptionPane.showInputDialog(this, "Nhập tên của bạn:");
    if (username == null || username.trim().isEmpty()) {
        username = "Người dùng ẩn danh"; // Tên mặc định nếu không nhập gì
    }
    
    // Cập nhật tiêu đề cửa sổ cho dễ nhìn
    this.setTitle("Chat Online - " + username);
    
    connectServer();
    }
private void connectServer() {
       try {
        Socket socket = new Socket("localhost", 1234); // Hoặc IP của bạn
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);

   out.println("JOIN:" + username);

        // THÊM ĐOẠN CODE NÀY ĐỂ LẮNG NGHE TIN NHẮN TỪ SERVER
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String msgFromServer;
   while ((msgFromServer = in.readLine()) != null) {
    if (msgFromServer.startsWith("[HỆ THỐNG]:")) {
        // Tách tên từ dòng thông báo để đưa vào cột Online bên phải
        String name = msgFromServer.replace("[HỆ THỐNG]: ", "").replace(" đã tham gia.", "").trim();
        if (!modelOnline.contains(name)) {
            modelOnline.addElement(name);
        }
    } else {
        // Đây là tin nhắn chat bình thường -> Hiển thị lên khung chat
        if (msgFromServer.startsWith(username + ":")) {
            // Đổi tên mình thành "Tôi" cho chuyên nghiệp
            txtChatContent.append(msgFromServer.replaceFirst(username + ":", "Tôi:") + "\n");
        } else {
            txtChatContent.append(msgFromServer + "\n");
        }
    }
}
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        txtChatContent = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtOnlineList = new javax.swing.JList<>();
        txtMessage = new javax.swing.JTextField();
        btnSend = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        txtChatContent.setEditable(false);
        txtChatContent.setBackground(new java.awt.Color(255, 255, 204));
        txtChatContent.setColumns(20);
        txtChatContent.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtChatContent.setForeground(new java.awt.Color(251, 150, 150));
        txtChatContent.setLineWrap(true);
        txtChatContent.setRows(5);
        txtChatContent.setWrapStyleWord(true);
        jScrollPane2.setViewportView(txtChatContent);

        txtOnlineList.setBackground(new java.awt.Color(244, 247, 248));
        txtOnlineList.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtOnlineList.setForeground(new java.awt.Color(255, 102, 153));
        jScrollPane3.setViewportView(txtOnlineList);

        txtMessage.setBackground(new java.awt.Color(255, 234, 225));
        txtMessage.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtMessage.setForeground(new java.awt.Color(251, 105, 105));

        btnSend.setBackground(new java.awt.Color(249, 238, 249));
        btnSend.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSend.setForeground(new java.awt.Color(116, 166, 239));
        btnSend.setText("Gửi");
        btnSend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtMessage)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 462, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(btnSend, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSend, javax.swing.GroupLayout.DEFAULT_SIZE, 54, Short.MAX_VALUE)
                    .addComponent(txtMessage))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendActionPerformed
  String msg = txtMessage.getText().trim();
    if (!msg.isEmpty() && out != null) {
        // CHỈ gửi lên Server, không tự in ra màn hình máy mình nữa
        out.println(username + ": " + msg); 
        
        txtMessage.setText("");
        txtMessage.requestFocus();
    } 
    }//GEN-LAST:event_btnSendActionPerformed

    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(() -> new ChatFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSend;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea txtChatContent;
    private javax.swing.JTextField txtMessage;
    private javax.swing.JList<String> txtOnlineList;
    // End of variables declaration//GEN-END:variables
}
