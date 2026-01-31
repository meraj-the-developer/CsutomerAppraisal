package appraisal;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;

import appraisal.database.DBUpdater;
import appraisal.database.DBUpdaterAppraisal;
import appraisal.entity.Appraisal;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.JTextField;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.util.List;
import java.awt.event.ActionEvent;

public class AppraisalPage extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7119398358260818226L;
	private JPanel contentPane;
	private JTextField apraisalNo;
	private JTextField custNo;
	private JTextField amount;
	private JTextField item;
	private JTextField itemof;
	protected static String id;
	JFileChooser fileChooser;  

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppraisalPage frame = new AppraisalPage(id);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	static JTextArea description = new JTextArea();
	static int count = 0;
	private JTextField txtPath;
	/**
	 * Create the frame.
	 */
	public AppraisalPage(String id) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 807, 539);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		description.setBounds(10, 126, 478, 363);
		contentPane.add(description);
		
		JLabel lblNewLabel_6 = new JLabel("Description :");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_6.setBounds(10, 102, 94, 14);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_1 = new JLabel("Appraisal No :");
		lblNewLabel_1.setBounds(402, 24, 67, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Customer No :");
		lblNewLabel_2.setBounds(402, 49, 69, 14);
		contentPane.add(lblNewLabel_2);
		
		apraisalNo = new JTextField();
		apraisalNo.setColumns(10);
		apraisalNo.setBounds(479, 21, 94, 20);
		contentPane.add(apraisalNo);
		
		custNo = new JTextField();
		custNo.setColumns(10);
		custNo.setBounds(479, 49, 94, 20);
		contentPane.add(custNo);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(498, 125, 151, 175);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_4 = new JLabel("Amount :");
		lblNewLabel_4.setBounds(520, 400, 46, 14);
		contentPane.add(lblNewLabel_4);
		
		amount = new JTextField();
		amount.setColumns(10);
		amount.setBounds(576, 397, 73, 20);
		contentPane.add(amount);
		
		JLabel lblNewLabel_3 = new JLabel("Iteam :");
		lblNewLabel_3.setBounds(498, 440, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		item = new JTextField();
		item.setColumns(10);
		item.setBounds(537, 437, 46, 20);
		contentPane.add(item);
		
		JLabel lblNewLabel_5 = new JLabel("of :");
		lblNewLabel_5.setBounds(593, 440, 25, 14);
		contentPane.add(lblNewLabel_5);
		
		itemof = new JTextField();
		itemof.setColumns(10);
		itemof.setBounds(610, 437, 39, 20);
		contentPane.add(itemof);
		
		List<Appraisal> listApraisal = new DBUpdaterAppraisal().getData(Integer.parseInt(id));
		
		
		
		JButton btnNewButton = new JButton("Next Item");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(listApraisal.isEmpty()) {
					JOptionPane.showMessageDialog(null, "No data found");
				} else {
				count++;
				if(count < listApraisal.size()) {
				
				apraisalNo.setText(listApraisal.get(count).getId().toString());
				custNo.setText(listApraisal.get(count).getCustomerId().getId().toString());
				
				Image image = Toolkit.getDefaultToolkit().createImage(listApraisal.get(count).getImage());
				  Image img = image.getScaledInstance(150,150,Image.SCALE_SMOOTH);
				  ImageIcon icon = new ImageIcon(img);
				  
				  lblNewLabel.setIcon(icon); 
				
				description.setText(listApraisal.get(count).getDescription());
				amount.setText(listApraisal.get(count).getAmount().toString());
				item.setText(listApraisal.get(count).getItemNO().toString());
				itemof.setText(listApraisal.get(count).getNoOfItem().toString());
				} else {
					 JOptionPane.showMessageDialog(null, "Appraisal Data is ended");
				}
			  }
			}
		});
		btnNewButton.setBounds(668, 11, 113, 35);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Previous Item");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(listApraisal.isEmpty()) {
					JOptionPane.showMessageDialog(null, "No data found");
				} else {
				count--;
				if(count >= 0) {
					Image image = Toolkit.getDefaultToolkit().createImage(listApraisal.get(count).getImage());
					  Image img = image.getScaledInstance(150,150,Image.SCALE_SMOOTH);
					  ImageIcon icon = new ImageIcon(img);
					  
					  lblNewLabel.setIcon(icon); 
				apraisalNo.setText(listApraisal.get(count).getId().toString());
				custNo.setText(listApraisal.get(count).getCustomerId().getId().toString());
				description.setText(listApraisal.get(count).getDescription());
				amount.setText(listApraisal.get(count).getAmount().toString());
				item.setText(listApraisal.get(count).getItemNO().toString());
				itemof.setText(listApraisal.get(count).getNoOfItem().toString());
				} else {
					 JOptionPane.showMessageDialog(null, "You already on first element of Appraisal");
				}
				}
			} 
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btnNewButton_1.setBounds(668, 49, 113, 41);
		contentPane.add(btnNewButton_1);
		
		
		
		
		JButton btnNewButton_2 = new JButton("First Item");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(listApraisal.isEmpty()) {
					JOptionPane.showMessageDialog(null, "No data found");
				} else {
				count = 0;
				  Image image = Toolkit.getDefaultToolkit().createImage(listApraisal.get(count).getImage());
				  Image img = image.getScaledInstance(150,150,Image.SCALE_SMOOTH);
				  ImageIcon icon = new ImageIcon(img);
				  
				  lblNewLabel.setIcon(icon); 
				apraisalNo.setText(listApraisal.get(count).getId().toString());
				custNo.setText(listApraisal.get(count).getCustomerId().getId().toString());
				description.setText(listApraisal.get(count).getDescription());
				amount.setText(listApraisal.get(count).getAmount().toString());
				item.setText(listApraisal.get(count).getItemNO().toString());
				itemof.setText(listApraisal.get(count).getNoOfItem().toString());				
				}
			}
		});
		btnNewButton_2.setBounds(668, 93, 113, 35);
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Last Item");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(listApraisal.isEmpty()) {
					JOptionPane.showMessageDialog(null, "No data found");
				} else {
				count = listApraisal.size() - 1;
				Image image = Toolkit.getDefaultToolkit().createImage(listApraisal.get(count).getImage());
				  Image img = image.getScaledInstance(150,150,Image.SCALE_SMOOTH);
				  ImageIcon icon = new ImageIcon(img);
				  
				  lblNewLabel.setIcon(icon); 
				apraisalNo.setText(listApraisal.get(count).getId().toString());
				custNo.setText(listApraisal.get(count).getCustomerId().getId().toString());
				description.setText(listApraisal.get(count).getDescription());
				amount.setText(listApraisal.get(count).getAmount().toString());
				item.setText(listApraisal.get(count).getItemNO().toString());
				itemof.setText(listApraisal.get(count).getNoOfItem().toString());
				}
			}
		});
		btnNewButton_3.setBounds(668, 134, 113, 35);
		contentPane.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Add New Item");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String appraiser = JOptionPane.showInputDialog("Please enter your name");
				String desc = description.getText();
				String amt = amount.getText(); 
				String a =txtPath.getText();
				Icon icon =lblNewLabel.getIcon();
				Appraisal appraisal = pojoins(desc, Integer.parseInt(amt), id, icon, a, appraiser);
				Appraisal ap = new DBUpdaterAppraisal().add(appraisal);
				if (ap != null) {
					listApraisal.add(ap);
		            JOptionPane.showMessageDialog(null, "Successfully Inserted");
		            clearField();
		            
		        } else {
		            JOptionPane.showMessageDialog(null, "Not Saved");
		        }
			}

		});
		btnNewButton_4.setBounds(668, 186, 113, 35);
		contentPane.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("Save Item");
		btnNewButton_5.setBounds(668, 228, 113, 32);
		contentPane.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Delete Item");
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String appraisalId = apraisalNo.getText();

	            if (new DBUpdaterAppraisal().delete(appraisalId)) {
	            	clearField();
	            	listApraisal.removeIf(obj -> obj.getId() == Integer.parseInt(appraisalId));
	                JOptionPane.showMessageDialog(null, "Deleted Updated");
	               

	            } else
	            {
	                JOptionPane.showMessageDialog(null, "Not Deleted");
	            }
	
			}
		});
		btnNewButton_6.setBounds(668, 265, 113, 35);
		contentPane.add(btnNewButton_6);
		
		JButton btnNewButton_7 = new JButton("Print");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				printRecord(contentPane);
			}
		});
		btnNewButton_7.setBounds(668, 316, 113, 36);
		contentPane.add(btnNewButton_7);
		
		JButton btnNewButton_8 = new JButton("Cancel");
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				clearField();
			}
			
		});
		btnNewButton_8.setBounds(668, 360, 113, 35);
		contentPane.add(btnNewButton_8);
		
		JButton btnNewButton_9 = new JButton("Home");
		btnNewButton_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				contentPane.setVisible(false);
				customerData e  = new customerData();
				e.frame1.setVisible(true);
				contentPane.setVisible(false);
				
			}
		});
		btnNewButton_9.setBounds(668, 408, 113, 35);
		contentPane.add(btnNewButton_9);
		
		JButton btnNewButton_10 = new JButton("Exit");
		btnNewButton_10.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnNewButton_10.setBounds(668, 454, 113, 35);
		contentPane.add(btnNewButton_10);
		
		JButton btnNewButton_11 = new JButton("Browse");
		btnNewButton_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				JButton btn = (JButton) e.getSource();  
				  
		        if (btn.equals(btnNewButton_11)) {  
		  
		            fileChooser = new JFileChooser("C:\\", FileSystemView.getFileSystemView());  
		            fileChooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "png", "tif", "gif", "bmp"));  
		            int returnVal = fileChooser.showOpenDialog(contentPane);  
		            if (returnVal == JFileChooser.APPROVE_OPTION) {  
		                String fileName = fileChooser.getSelectedFile().getName();  
		                String extension = fileName.substring(fileName.lastIndexOf("."));  
		                if (extension.equalsIgnoreCase(".jpg") || extension.equalsIgnoreCase(".png")  
		                        || extension.equalsIgnoreCase(".bmp") || extension.equalsIgnoreCase(".tif")  
		                        || extension.equalsIgnoreCase(".gif")) {  
		                    txtPath.setText(fileChooser.getSelectedFile().getPath());  
		                } else {  
		                	 JOptionPane.showMessageDialog(null, "Kindly Select Image File Only");  
		                }  
		            } else {  
		                txtPath.setText("No File Uploaded");  
		            }  
		        }  
		    }  
			
		});
		btnNewButton_11.setBounds(520, 355, 98, 23);
		contentPane.add(btnNewButton_11);
		
		txtPath = new JTextField();
		txtPath.setBounds(498, 324, 151, 20);
		contentPane.add(txtPath);
		txtPath.setColumns(10);
		
		JLabel lblNewLabel_7 = new JLabel("Add Image :");
		lblNewLabel_7.setBounds(535, 308, 59, 14);
		contentPane.add(lblNewLabel_7);
	}
	
public Appraisal pojoins(String description1, Integer amount1, String id2, Icon icon, String a, String appraiser) {
		
		Appraisal appraisal = new Appraisal();
		appraisal.setCustomerId(new DBUpdater().getSingleData(Integer.parseInt(id2)));
		appraisal.setDescription(description1);
		appraisal.setAmount(amount1);
		appraisal.setPhoto(a);
		appraisal.setAppraiser(appraiser);
		return appraisal;
	}


private void clearField() {
		
		custNo.setText("");
		amount.setText("");
		item.setText("");
		itemof.setText("");/* */
		txtPath.setText("");
		apraisalNo.setText("");
		description.setText("");
	}

private void printRecord(JPanel panel){
    // Create PrinterJob Here
    PrinterJob printerJob = PrinterJob.getPrinterJob();
    // Set Printer Job Name
    printerJob.setJobName("Print Record");
    // Set Printable
    printerJob.setPrintable(new Printable() {
        @Override
        public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
            if(pageIndex > 0){
                return Printable.NO_SUCH_PAGE;
            }
            
            Graphics2D graphics2D = (Graphics2D)graphics;
            graphics2D.translate(pageFormat.getImageableX()+10, pageFormat.getImageableY()+10);
            graphics2D.scale(0.5, 0.5);
            panel.paint(graphics2D);
            return Printable.PAGE_EXISTS;
        }
    });
    
    boolean returningResult = printerJob.printDialog();
    if(returningResult){
        try{
            printerJob.print();
        }catch (PrinterException printerException){
            JOptionPane.showMessageDialog(this, "Print Error: " + printerException.getMessage());
        }
    }
}
}
