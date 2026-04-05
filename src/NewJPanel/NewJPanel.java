package NewJPanel;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class NewJFrame extends javax.swing.JFrame {

    DefaultTableModel modelo;

    public NewJFrame() {
        initComponents();

        // Configurar modelo de la tabla
        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Edad");

        jTableDatos.setModel(modelo);
    }

    // Método principal
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new NewJFrame().setVisible(true);
        });
    }


    // INSERTAR
    private void btnInsertarActionPerformed(java.awt.event.ActionEvent evt) {
        String id = txtId.getText();
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String edad = txtEdad.getText();

        if (id.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || edad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return;
        }

        modelo.addRow(new Object[]{id, nombre, apellido, edad});
        limpiar();
    }

    // ELIMINAR
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        int fila = jTableDatos.getSelectedRow();
        if (fila >= 0) {
            modelo.removeRow(fila);
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una fila");
        }
    }

    // ACTUALIZAR
    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        int fila = jTableDatos.getSelectedRow();
        if (fila >= 0) {
            modelo.setValueAt(txtId.getText(), fila, 0);
            modelo.setValueAt(txtNombre.getText(), fila, 1);
            modelo.setValueAt(txtApellido.getText(), fila, 2);
            modelo.setValueAt(txtEdad.getText(), fila, 3);
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una fila");
        }
    }

    // MOSTRAR DATOS EN CAMPOS
    private void jTableDatosMouseClicked(java.awt.event.MouseEvent evt) {
        int fila = jTableDatos.getSelectedRow();
        txtId.setText(jTableDatos.getValueAt(fila, 0).toString());
        txtNombre.setText(jTableDatos.getValueAt(fila, 1).toString());
        txtApellido.setText(jTableDatos.getValueAt(fila, 2).toString());
        txtEdad.setText(jTableDatos.getValueAt(fila, 3).toString());
    }

    // LIMPIAR CAMPOS
    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
    }

    // -------------------------------
    // Código autogenerado por NetBeans
    // -------------------------------
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDatos = new javax.swing.JTable();
        jLabelTitulo = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        txtEdad = new javax.swing.JTextField();
        btnInsertar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CRUD Personas");

        jLabelTitulo.setText("Gestión de Personas");

        jTableDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "Nombre", "Apellido", "Edad"}
        ));
        jTableDatos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableDatosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableDatos);

        btnInsertar.setText("Insertar");
        btnInsertar.addActionListener(this::btnInsertarActionPerformed);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(e -> limpiar());

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        // Layout automático
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtId, 100, 100, 100)
                    .addComponent(txtNombre, 100, 100, 100)
                    .addComponent(txtApellido, 100, 100, 100)
                    .addComponent(txtEdad, 100, 100, 100)
                    .addComponent(btnInsertar)
                    .addComponent(btnLimpiar))
                .addGap(30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelTitulo)
                    .addComponent(jScrollPane1, 400, 400, 400)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnEliminar)
                        .addGap(20)
                        .addComponent(btnActualizar)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20)
                .addComponent(jLabelTitulo)
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtId)
                        .addGap(10)
                        .addComponent(txtNombre)
                        .addGap(10)
                        .addComponent(txtApellido)
                        .addGap(10)
                        .addComponent(txtEdad)
                        .addGap(10)
                        .addComponent(btnInsertar)
                        .addGap(10)
                        .addComponent(btnLimpiar))
                    .addComponent(jScrollPane1))
                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnEliminar)
                    .addComponent(btnActualizar))
                .addGap(20))
        );

        pack();
    }

    // Variables
    private javax.swing.JButton btnInsertar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableDatos;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtEdad;
}
   /* /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
