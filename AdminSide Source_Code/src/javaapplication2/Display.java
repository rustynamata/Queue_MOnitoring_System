
package javaapplication2;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.util.Observable;
import java.util.Observer;

public class Display extends ObserverFrame  implements Observer {
     connecting db = new connecting();

    Display(){
        initComponents();
        setVisible(true);
        ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice[] devices = ge.getScreenDevices();
         if (devices.length > 1) {
            // If there is a second screen, use it
            GraphicsDevice secondScreen = devices[1];
            Rectangle bounds = secondScreen.getDefaultConfiguration().getBounds();
            setLocation(bounds.x, bounds.y);
            setExtendedState(MAXIMIZED_BOTH);
            //GraphicsConfiguration config = secondScreen.getDefaultConfiguration();
            //setLocation(config.getBounds().getLocation());
        }
        
        
    }

    @Override
    public void update(Observable o, Object arg) {
        if (o instanceof Subject) {
            String data = (String) arg;
            accomodating.setText(""+data);
            javax.swing.JLabel[] labels = {inq1,inq2,inq3,inq4,inq5, inq6};
            for(int i = db.nextBtnFetch(),a = 0; i<=db.nextBtnFetch()+5;i++,a++){
                    labels[a].setText(String.valueOf(i));}
            
        }
    }
/*    
    public void DiplayUpt(String Text){
        accomodating.setText(Text);
        javax.swing.JLabel[] labels = {inq1,inq2,inq3,inq4,inq5, inq6};
        for(int i = db.nextBtnFetch(),a = 0; i<=db.nextBtnFetch()+5;i++,a++){
                labels[a].setText(String.valueOf(i));
        }
    }*/
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        accomodating = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        inq1 = new javax.swing.JLabel();
        inq2 = new javax.swing.JLabel();
        inq3 = new javax.swing.JLabel();
        inq4 = new javax.swing.JLabel();
        inq5 = new javax.swing.JLabel();
        inq6 = new javax.swing.JLabel();
        inq7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1400, 730));
        getContentPane().setLayout(null);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1);
        jPanel1.setBounds(757, 133, 100, 100);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("ACCOMMODATING NUMBER");
        jLabel1.setVerticalTextPosition(javax.swing.SwingConstants.TOP);

        accomodating.setFont(new java.awt.Font("Courier New", 1, 250)); // NOI18N
        accomodating.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        accomodating.setText("000");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(97, 97, 97)
                        .addComponent(accomodating, javax.swing.GroupLayout.PREFERRED_SIZE, 508, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(202, 202, 202)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(115, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(157, 157, 157)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(accomodating, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(211, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 0, 720, 710);

        jPanel3.setInheritsPopupMenu(true);
        jPanel3.setMinimumSize(new java.awt.Dimension(1600, 720));
        jPanel3.setPreferredSize(new java.awt.Dimension(1600, 720));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("IN-QUEUE LIST");

        inq1.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        inq1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        inq2.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        inq2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        inq3.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        inq3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        inq4.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        inq4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        inq5.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        inq5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        inq6.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        inq6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        inq7.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        inq7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        inq7.setMinimumSize(new java.awt.Dimension(1400, 720));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 175, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(inq7, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inq6, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inq5, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inq4, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inq3, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inq2, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inq1, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(170, 170, 170))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(59, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(inq1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(inq2, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(inq3, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(inq4, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(inq5, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(inq6, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(inq7, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
        );

        getContentPane().add(jPanel3);
        jPanel3.setBounds(740, 0, 600, 710);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Display().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel accomodating;
    private javax.swing.JLabel inq1;
    private javax.swing.JLabel inq2;
    private javax.swing.JLabel inq3;
    private javax.swing.JLabel inq4;
    private javax.swing.JLabel inq5;
    private javax.swing.JLabel inq6;
    private javax.swing.JLabel inq7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
    private final GraphicsEnvironment ge;
}
