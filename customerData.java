package appraisal;

import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import appraisal.database.DBUpdater;
import appraisal.entity.CustomerAddress;
import appraisal.entity.CustomerData;
import appraisal.entity.Gender;

import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.util.Date;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import com.toedter.calendar.JDateChooser;

public class customerData extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5031586594338503611L;
	
	private JTextField appraisalNo;
	private JTextField customerNo;
	private JTextField appraiser;
	private JTextField item;
	private JTextField first;
	private JTextField middle;
	private JTextField last;
	private JTextField address1;
	private JTextField address2;
	private JTextField textField_2;
	private JTextField street;
	private JTextField city;
	private JTextField state;
	private JTextField zip;
	private JTextField country;
	protected Object frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					customerData window = new customerData();
					window.frame1.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	static JDateChooser dateVariable1 = new JDateChooser();
	@SuppressWarnings("rawtypes")
	static JComboBox gender = new JComboBox();
	/**
	 * Create the application.
	 */
	public customerData() {
		initialize();
	}
	static int count = 0;
	
	JFrame frame1 = new JFrame("Home");
	/**
	 * Initialize the contents of the frame.
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	private void initialize() {
		
		frame1.setBounds(100, 100, 808, 539);
		frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame1.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(10, 11, 783, 479);
		frame1.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Appraisal No :");
		lblNewLabel.setBounds(32, 38, 78, 14);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Customer No :");
		lblNewLabel_1.setBounds(30, 82, 80, 14);
		panel.add(lblNewLabel_1);
		
		appraisalNo = new JTextField();
		appraisalNo.setBounds(120, 35, 94, 20);
		panel.add(appraisalNo);
		appraisalNo.setColumns(10);
	
		
		dateVariable1.setBounds(277, 35, 105, 23);
		panel.add(dateVariable1);
		
		customerNo = new JTextField();
		customerNo.setBounds(120, 79, 94, 20);
		panel.add(customerNo);
		customerNo.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Date :");
		lblNewLabel_2.setBounds(237, 38, 41, 14);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Appraiser :");
		lblNewLabel_3.setBounds(417, 38, 62, 14);
		panel.add(lblNewLabel_3);
		
		appraiser = new JTextField();
		appraiser.setBounds(480, 35, 86, 20);
		panel.add(appraiser);
		appraiser.setColumns(10);
		
		Button button = new Button("Clear");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				clearField();
			}
		});
		button.setBounds(248, 114, 70, 22);
		panel.add(button);
		
		Button button_1 = new Button("Find");
		button_1.setBounds(347, 114, 70, 22);
		panel.add(button_1);
		
		JLabel lblNewLabel_4 = new JLabel("No of Item :");
		lblNewLabel_4.setBounds(440, 82, 70, 14);
		panel.add(lblNewLabel_4);
		
		item = new JTextField();
		item.setBounds(508, 79, 58, 20);
		panel.add(item);
		item.setColumns(10);
		
		JLabel lblNewLabel_5 = new JLabel("Name :");
		lblNewLabel_5.setBounds(65, 215, 46, 14);
		panel.add(lblNewLabel_5);
		
		
		gender.setModel(new DefaultComboBoxModel(new String[] {" ", "M", "F", "O"}));
		gender.setBounds(121, 212, 47, 20);
		panel.add(gender);
		
		first = new JTextField();
		first.setBounds(213, 212, 105, 20);
		panel.add(first);
		first.setColumns(10);
		
		middle = new JTextField();
		middle.setBounds(362, 212, 69, 20);
		panel.add(middle);
		middle.setColumns(10);
		
		last = new JTextField();
		last.setBounds(461, 212, 105, 20);
		panel.add(last);
		last.setColumns(10);
		
		List<CustomerData> listCD = new DBUpdater().getData();
		
		JButton btnShowItem = new JButton("Show Items");
		btnShowItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if(listCD.isEmpty()) {
					JOptionPane.showMessageDialog(null, "No data found");
				} else {
				clearField();
				count = 0;
				if(listCD.get(count).getAppraisalId() != null) {
				appraisalNo.setText(listCD.get(count).getAppraisalId().toString());
				appraiser.setText(listCD.get(count).getAppraiser());
				item.setText(listCD.get(count).getNoItem().toString());
				}
				customerNo.setText(listCD.get(count).getId().toString());
				dateVariable1.setDate(listCD.get(count).getAnniversary());
				first.setText(listCD.get(count).getFirstName());
				middle.setText(listCD.get(count).getMiddleName());
				last.setText(listCD.get(count).getLastName());
				gender.getModel().setSelectedItem(listCD.get(count).getGender());
				/* gender.setSelectedItem(listCD.get(count).getGender()); */
				address1.setText(listCD.get(count).getCustomerAddress().getAddress1());
				address2.setText(listCD.get(count).getCustomerAddress().getAddress2());
				street.setText(listCD.get(count).getCustomerAddress().getStreet());
				state.setText(listCD.get(count).getCustomerAddress().getState());
				city.setText(listCD.get(count).getCustomerAddress().getCity());
				zip.setText(listCD.get(count).getCustomerAddress().getZip().toString());
				country.setText(listCD.get(count).getCustomerAddress().getCountry());
				}
			}
		});
		btnShowItem.setBounds(657, 32, 105, 22);
		panel.add(btnShowItem);
		
		JButton btnAddItem = new JButton("Add Item");
		btnAddItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				Date dt = dateVariable1.getDate();
				String appraisers = appraiser.getText();
				String nitem = item.getText(); 
				String first1 = first.getText(); 
				String middle1 = middle.getText(); 
				String last1 = last.getText(); 
				String gender1 = gender.getSelectedItem().toString();
				String add1 = address1.getText(); 
				String add2 = address2.getText(); 
				String street2 = street.getText(); 
				String state2 = state.getText(); 
				String city2 = city.getText(); 
				String zip2 = zip.getText(); 
				String country2 = country.getText(); 
				
				CustomerData customerData = pojoins((Date) dt,appraisers,nitem,first1,middle1,last1,gender1,add1,add2,street2,state2,city2,zip2,country2);
				CustomerData cd = new DBUpdater().add(customerData);
				if (cd != null) {
					clearField();
					listCD.add(cd);
		            JOptionPane.showMessageDialog(null, "Successfully Inserted");
		            
		            
		        } else {
		            JOptionPane.showMessageDialog(null, "Not Saved");
		        }
			}
		});
		btnAddItem.setBounds(657, 68, 105, 23);
		panel.add(btnAddItem);
		
		JLabel lblNewLabel_6 = new JLabel("Address Line#1 :");
		lblNewLabel_6.setBounds(17, 266, 105, 14);
		panel.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Address Line#2 :");
		lblNewLabel_7.setBounds(17, 308, 105, 14);
		panel.add(lblNewLabel_7);
		
		address1 = new JTextField();
		address1.setBounds(121, 263, 334, 20);
		panel.add(address1);
		address1.setColumns(10);
		
		address2 = new JTextField();
		address2.setBounds(121, 305, 334, 20);
		panel.add(address2);
		address2.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(480, 263, 86, 20);
		panel.add(textField_2);
		textField_2.setColumns(10);
		
		JLabel lblNewLabel_8 = new JLabel("Street :");
		lblNewLabel_8.setBounds(62, 366, 48, 14);
		panel.add(lblNewLabel_8);
		
		street = new JTextField();
		street.setBounds(120, 363, 286, 20);
		panel.add(street);
		street.setColumns(10);
		
		JLabel lblNewLabel_9 = new JLabel("City :");
		lblNewLabel_9.setBounds(440, 366, 30, 14);
		panel.add(lblNewLabel_9);
		
		city = new JTextField();
		city.setBounds(480, 363, 86, 20);
		panel.add(city);
		city.setColumns(10);
		
		state = new JTextField();
		state.setBounds(120, 418, 105, 20);
		panel.add(state);
		state.setColumns(10);
		
		JLabel lblNewLabel_10 = new JLabel("State :");
		lblNewLabel_10.setBounds(65, 421, 45, 14);
		panel.add(lblNewLabel_10);
		
		JLabel lblNewLabel_11 = new JLabel("Zip :");
		lblNewLabel_11.setBounds(261, 421, 46, 14);
		panel.add(lblNewLabel_11);
		
		JLabel lblNewLabel_12 = new JLabel("Country :");
		lblNewLabel_12.setBounds(421, 421, 58, 14);
		panel.add(lblNewLabel_12);
		
		zip = new JTextField();
		zip.setBounds(306, 418, 86, 20);
		panel.add(zip);
		zip.setColumns(10);
		
		country = new JTextField();
		country.setBounds(480, 418, 86, 20);
		panel.add(country);
		country.setColumns(10);
		
		JLabel lblNewLabel_13 = new JLabel("Title :");
		lblNewLabel_13.setBounds(122, 187, 30, 14);
		panel.add(lblNewLabel_13);
		
		JLabel lblNewLabel_14 = new JLabel("First :");
		lblNewLabel_14.setBounds(248, 187, 30, 14);
		panel.add(lblNewLabel_14);
		
		JLabel lblNewLabel_15 = new JLabel("Middle :");
		lblNewLabel_15.setBounds(371, 187, 46, 14);
		panel.add(lblNewLabel_15);
		
		JLabel lblNewLabel_16 = new JLabel("Last :");
		lblNewLabel_16.setBounds(491, 187, 46, 14);
		panel.add(lblNewLabel_16);
		
		JButton btnNewButton = new JButton("Appraisal");
		btnNewButton.addActionListener(new ActionListener() {
			
		
				@Override
				public void actionPerformed(ActionEvent arg0) {
					// TODO Auto-generated method stub
					
				
				/* this.setVisible(false); */
					String a = customerNo.getText();
					if(!a.isEmpty()) {
					frame1.setVisible(false);
					AppraisalPage e  = new AppraisalPage(customerNo.getText());
					e.setVisible(true);
					} else {
			            JOptionPane.showMessageDialog(null, "Customer Data not present");
			        }
				}
		});
		btnNewButton.setBounds(657, 102, 105, 47);
		panel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Save");
		btnNewButton_1.setBounds(657, 160, 105, 23);
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Print");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				
				 printRecord(panel);
			}
		});
		btnNewButton_2.setBounds(657, 206, 105, 23);
		panel.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Next");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(listCD.isEmpty()) {
					JOptionPane.showMessageDialog(null, "No data found");
				} else {
				clearField();
				count++;
				if(count < listCD.size()) {
					if(listCD.get(count).getAppraisalId() != null) {
						appraisalNo.setText(listCD.get(count).getAppraisalId().toString());
						appraiser.setText(listCD.get(count).getAppraiser());
						item.setText(listCD.get(count).getNoItem().toString());
						}
						customerNo.setText(listCD.get(count).getId().toString());
						dateVariable1.setDate(listCD.get(count).getAnniversary());
						first.setText(listCD.get(count).getFirstName());
						middle.setText(listCD.get(count).getMiddleName());
						last.setText(listCD.get(count).getLastName());
						gender.getModel().setSelectedItem(listCD.get(count).getGender());
						address1.setText(listCD.get(count).getCustomerAddress().getAddress1());
						address2.setText(listCD.get(count).getCustomerAddress().getAddress2());
						street.setText(listCD.get(count).getCustomerAddress().getStreet());
						state.setText(listCD.get(count).getCustomerAddress().getState());
						city.setText(listCD.get(count).getCustomerAddress().getCity());
						zip.setText(listCD.get(count).getCustomerAddress().getZip().toString());
						country.setText(listCD.get(count).getCustomerAddress().getCountry());
				} else {
					 JOptionPane.showMessageDialog(null, "Customer Data is ended");
				}
				}
			}
		});
		btnNewButton_3.setBounds(657, 251, 105, 23);
		panel.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Previous");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(listCD.isEmpty()) {
					JOptionPane.showMessageDialog(null, "No data found");
				} else {
				clearField();
				count--;
				if(count >= 0) {
					if(listCD.get(count).getAppraisalId() != null) {
						appraisalNo.setText(listCD.get(count).getAppraisalId().toString());
						appraiser.setText(listCD.get(count).getAppraiser());
						item.setText(listCD.get(count).getNoItem().toString());
						}
						customerNo.setText(listCD.get(count).getId().toString());
						dateVariable1.setDate(listCD.get(count).getAnniversary());
						first.setText(listCD.get(count).getFirstName());
						middle.setText(listCD.get(count).getMiddleName());
						last.setText(listCD.get(count).getLastName());
						gender.getModel().setSelectedItem(listCD.get(count).getGender());
						address1.setText(listCD.get(count).getCustomerAddress().getAddress1());
						address2.setText(listCD.get(count).getCustomerAddress().getAddress2());
						street.setText(listCD.get(count).getCustomerAddress().getStreet());
						state.setText(listCD.get(count).getCustomerAddress().getState());
						city.setText(listCD.get(count).getCustomerAddress().getCity());
						zip.setText(listCD.get(count).getCustomerAddress().getZip().toString());
						country.setText(listCD.get(count).getCustomerAddress().getCountry());
				} else {
					 JOptionPane.showMessageDialog(null, "You already on first element of Customer Data");
				}
				}
			}
		});
		btnNewButton_4.setBounds(657, 273, 105, 23);
		panel.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("Last");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(listCD.isEmpty()) {
					JOptionPane.showMessageDialog(null, "No data found");
				} else {
				clearField();
				count = listCD.size() - 1;
				if(listCD.get(count).getAppraisalId() != null) {
					appraisalNo.setText(listCD.get(count).getAppraisalId().toString());
					appraiser.setText(listCD.get(count).getAppraiser());
					item.setText(listCD.get(count).getNoItem().toString());
					}
					customerNo.setText(listCD.get(count).getId().toString());
					dateVariable1.setDate(listCD.get(count).getAnniversary());
					first.setText(listCD.get(count).getFirstName());
					middle.setText(listCD.get(count).getMiddleName());
					last.setText(listCD.get(count).getLastName());
					gender.getModel().setSelectedItem(listCD.get(count).getGender());
					address1.setText(listCD.get(count).getCustomerAddress().getAddress1());
					address2.setText(listCD.get(count).getCustomerAddress().getAddress2());
					street.setText(listCD.get(count).getCustomerAddress().getStreet());
					state.setText(listCD.get(count).getCustomerAddress().getState());
					city.setText(listCD.get(count).getCustomerAddress().getCity());
					zip.setText(listCD.get(count).getCustomerAddress().getZip().toString());
					country.setText(listCD.get(count).getCustomerAddress().getCountry());
				}
			}
		});
		btnNewButton_5.setBounds(657, 293, 105, 23);
		panel.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Delete");
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String customerID = customerNo.getText();

				if(JOptionPane.showConfirmDialog(btnNewButton_6, "You want to delete this record?") == 0) {
					   if (new DBUpdater().delete(customerID)) {		      
			            	listCD.removeIf(obj -> obj.getId() == Integer.parseInt(customerID));
			                JOptionPane.showMessageDialog(null, "Deleted Updated");
			                clearField();

			            } else
			            {
			                JOptionPane.showMessageDialog(null, "Not Deleted");
			            }
				} 
			
			}
		});
		btnNewButton_6.setBounds(657, 340, 105, 23);
		panel.add(btnNewButton_6);
		
		JButton btnNewButton_7 = new JButton("Cancel");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clearField();
			}
		});
		btnNewButton_7.setBounds(657, 374, 105, 23);
		panel.add(btnNewButton_7);
		
		JButton btnNewButton_8 = new JButton("Exit");
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnNewButton_8.setBounds(657, 417, 105, 23);
		panel.add(btnNewButton_8);
		
	}
	
	public CustomerData pojoins(Date date1, String appraisers, String nitem, String first, String middle, String last, String gender1, String add1, String add2, String street2, String state2, String city2, String zip2, String country2) {
		
		CustomerData customerData = new CustomerData();
		
		customerData.setGender(Gender.valueOf(gender1));
		customerData.setFirstName(first);
		customerData.setMiddleName(middle);
		customerData.setLastName(last);
		customerData.setReferredByName(nitem);
		customerData.setAnniversary(convertUtilToSql(date1));
		customerData.setCustomerCategory(1);
		
		CustomerAddress customerAddress = new CustomerAddress();
		customerAddress.setAddress1(add1);
		customerAddress.setAddress2(add2);
		customerAddress.setCity(city2);
		customerAddress.setCountry(country2);
		customerAddress.setState(state2);
		customerAddress.setStreet(street2);
		customerAddress.setZip(Integer.parseInt(zip2));
		
		customerData.setCustomerAddress(customerAddress);
		return customerData;
	}
	
	private static java.sql.Date convertUtilToSql(java.util.Date uDate) {
        java.sql.Date sDate = new java.sql.Date(uDate.getTime());
        return sDate;
    }
	
	public void clearField() {
		
        appraisalNo.setText("");
		customerNo.setText("");
		appraiser.setText("");
		item.setText("");
		first.setText("");
		middle.setText("");
		last.setText("");
		address1.setText("");
		address2.setText("");
		street.setText("");
		state.setText("");
		city.setText("");
		zip.setText("");
		country.setText("");
		dateVariable1.setCalendar(null);
		gender.setSelectedIndex(-1);
	}
	
	
    private void printRecord(JPanel panel){
        PrinterJob printerJob = PrinterJob.getPrinterJob();
        printerJob.setJobName("Print Record");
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
