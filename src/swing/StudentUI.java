package swing;

import java.awt.Color;
import java.awt.TextArea;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class StudentUI extends JFrame {
	
	 JTextField  idField,nameField, courseField, emailField;
	
	StudentUI(){
		setTitle("Student Management System");
		setSize(700,500);
		setLayout(null);
		
		//Id
		JLabel idLabel = new JLabel("ID :");
		idLabel.setBounds(150,80,100,30);
		
		idField =new JTextField();
		idField.setBounds(250,80,200,30);
		
		// 🔹 Name
		JLabel nameLabel = new JLabel("Name:");
		nameLabel.setBounds(150, 140, 100, 30);

		nameField = new JTextField();
		nameField.setBounds(250, 140, 200, 30);

		// 🔹 Course
		JLabel courseLabel = new JLabel("Course:");
		courseLabel.setBounds(150, 200, 100, 30);

		courseField = new JTextField();
		courseField.setBounds(250, 200, 200, 30);

		// 🔹 Email
		JLabel emailLabel = new JLabel("Email:");
		emailLabel.setBounds(150, 260, 100, 30);

		emailField = new JTextField();
		emailField.setBounds(250, 260, 200, 30);

		// 🔹 Buttons
		JButton addBtn = new JButton("Add");
		addBtn.setBounds(200, 330, 100, 30);
		addBtn.setBackground(Color.GREEN);

		JButton clearBtn = new JButton("Clear");
		clearBtn.setBounds(320, 330, 100, 30);
		clearBtn.setBackground(Color.CYAN);
        
		
		// Textarea 
		JTextArea area = new JTextArea();
		area.setBounds(150,380,300,100);
		
		
        // Add Components
		add(idLabel);
		add(idField);
        add(nameLabel);
        add(nameField);
        add(emailLabel);
        add(emailField);
        add(courseLabel);
        add(courseField);
        add(addBtn);
        add(clearBtn);
        add(area);
        
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String idText = idField.getText();

                // ✅ Validate ID
                if (!idText.matches("\\d+")) {
                    area.setText("ID must contain only numbers!");
                    return;
                }

                int id = Integer.parseInt(idText);

                // ✅ Validate Name
                String name = nameField.getText();
                if (!name.matches("[a-zA-Z ]+")) {
                    area.setText("Name should contain only letters!");
                    return;
                }

                // ✅ Validate Course
                String course = courseField.getText();
                if (!course.matches("[a-zA-Z + ]+")) {
                    area.setText("Course should contain only letters!");
                    return;
                }

                // ✅ Validate Email
                String email = emailField.getText();
                if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                    area.setText("Invalid Email Format!");
                    return;
                }

                try {
                    // ✅ Connect to DB
                    java.sql.Connection con = DBConnection.getConnection();

                    String query = "INSERT INTO students VALUES (?, ?, ?, ?)";
                    java.sql.PreparedStatement ps = con.prepareStatement(query);

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, course);
                    ps.setString(4, email);

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        area.setText("Student Added Successfully!");
                    } else {
                        area.setText("Insert Failed!");
                    }

                    con.close();

                } catch (Exception ex) {
                    ex.printStackTrace();
                    area.setText("Database Error!");
                }
            }
        });
        
        
        clearBtn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
		
				idField.setText("");
				nameField.setText("");
				courseField.setText("");
				emailField.setText("");	
				area.setText("");
			}
		});
        
        
        
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
             
	}
	
	

	public static void main(String[] args) {
		
		StudentUI sd = new StudentUI();
	}

}
