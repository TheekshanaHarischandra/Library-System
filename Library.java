import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Library extends JFrame implements ActionListener
{
	ArrayList<String> books = new ArrayList <>();
	
	JButton Showbutton,Insertbutton,Borrowbutton;
	JTextArea outPutArea;
	
	public Library()
	{
		books.add("Emma");
		books.add("Dracula");
		books.add("Frankenstine");
		
		setLayout(null);
		Showbutton = new JButton("Show Books");
		Showbutton.setBounds(0,50,120,50);
		Showbutton.addActionListener(this);
		add(Showbutton);
		
		Insertbutton = new JButton("Insert Book");
		Insertbutton.setBounds(220,50,120,50);
		Insertbutton.addActionListener(this);
		add(Insertbutton);
		
		Borrowbutton = new JButton("Borrow Book");
		Borrowbutton.setBounds(440,50,120,50);
		Borrowbutton.addActionListener(this);
		add(Borrowbutton);
		
		outPutArea = new JTextArea();
		outPutArea.setEditable(false);
		outPutArea.setFont(new Font("Arial" , Font.PLAIN , 14));
		
		JScrollPane scrollPane = new JScrollPane(outPutArea);
        scrollPane.setBounds(0, 125, 560, 150);
        add(scrollPane);
		
		
		setTitle("Library System");
		setSize(560,600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setLocationRelativeTo(null);
		
		ImageIcon image = new ImageIcon("logo.png");
		setIconImage(image.getImage());
	}
	
	public void Insert(String name)
	{
		books.add(name);
		System.out.println("added "+name);
	}
	
	
	public void Show()
	{
		StringBuilder output = new StringBuilder("Books in Library \n\n");
		for(String book :books)
			{
				//System.out.println(book);
				output.append(book).append("\n");
			}
			outPutArea.setText(output.toString());
			
		
	}
	

	public void Borrow(String name)
	{
		if(books.remove(name))
		{
			JOptionPane.showMessageDialog(this,"You borrowed " + name);
		}
		else
		{
			JOptionPane.showMessageDialog(this,"Book not found");
		}
	}
	
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==Showbutton)
		{
			Show();
		}
		else if (e.getSource() == Insertbutton)
		{
            String name = JOptionPane.showInputDialog(this, "Enter book name:");
            if (name != null && !name.trim().isEmpty())
			{
                Insert(name.trim());
            }
		}
		else if (e.getSource() == Borrowbutton)
		{
			String name = JOptionPane.showInputDialog(this,"Enter book name");
			if(name != null && !name.trim().isEmpty())
			{
				Borrow(name.trim());
			}
		}
	}
	
	public static void main(String args[])
	{
		
		Library lib = new Library();
	}
}