package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import java.text.SimpleDateFormat;
import java.util.List;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Coordinate;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Guard;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Mobile;

@Service
public class MailMessageServiceImpl implements MailMessageService {

	
	//private final static String URL="https://173.212.214.70:8443/mirukuzuno-backend-1.0-plain?token=";
	private final static String URL="https://192.168.55.100:8443?token=";

	@Autowired
	Environment environment;
	
	@Autowired
	private JavaMailSender sender;

	@Override
	public void guardAddedMessage(Guard guard) {
		
		MimeMessage message;
		MimeMessageHelper helper;		
		
		
		message = sender.createMimeMessage();
		helper = new MimeMessageHelper(message);
		
		try {
			helper.setTo(guard.getEmail());
			helper.setSubject("Añadido como guardián en la aplicación Mirukuzuno");
			helper.setText("Hola<br>" + guard.getVictim().getName()  + " " + guard.getVictim().getLastname() + " te ha puesto como su guardián en la aplicacion mirukuzuno.<br> Cada vez que se active una alerta te mandaremos un mensaje.<br> Utiliza la siguiente URL: <a href=\""+ URL + guard.getToken() +"\">"+ URL + guard.getToken() +"</a>  para el control de " + guard.getVictim().getName(), true);
			sender.send(message);
		} catch (MessagingException e) {
			
		}
		
		
	}

	@Override
	public void alertActive(Mobile mobile, Coordinate coordinate) {
		// TODO Auto-generated method stub
		
		MimeMessage message;
		MimeMessageHelper helper;		
		List<Guard> guards;
		String subject;
		String text;
		SimpleDateFormat dateformat;
		
		dateformat=new SimpleDateFormat("dd-mm-yyyy hh:mm:ss");
		
		subject="Alerta de " +  mobile.getVictim().getName()  + " " + mobile.getVictim().getLastname();
		

		
		
		message = sender.createMimeMessage();
		helper = new MimeMessageHelper(message);
		
		for (int i=0;i<mobile.getVictim().getGuards().size();i++) {
			
			text="Hola<br>" + mobile.getVictim().getName()  + " " + mobile.getVictim().getLastname() + " Ha activado una alerta.<br>";
			if (coordinate!=null) {
				
				
				
				text=text + "Su última localización registrada es a las " + dateformat.format(coordinate.getDatetime())  +" y su ubicación es <a href=\"http://maps.google.com/maps?q="+ coordinate.getLat() +"," + coordinate.getLng() +"\">http://maps.google.com/maps?q="+ coordinate.getLat() +"," + coordinate.getLng() +  "</a><br>";
				
				
				
			}
			else {

				text=text + "Pero no tenemos ninguna localización de donde puede estar.<br>";

				
				
			}
			
			text=text +"Usa la siguiente URL: <a href=\""+ URL + mobile.getVictim().getGuards().get(i).getToken() + "\">"+ URL + mobile.getVictim().getGuards().get(i).getToken() +"</a> para tener más información de lo que pasa.<br>";
			
		
		
		
		try {
			helper.setTo(mobile.getVictim().getGuards().get(i).getEmail());
			helper.setSubject(subject);
			helper.setText(text,true);
			sender.send(message);
		} catch (MessagingException e) {
			
		}
		
		}
	}

	@Override
	public void forcedLogout(Mobile mobile, Coordinate coordinate) {
		// TODO Auto-generated method stub
		
		
		MimeMessage message;
		MimeMessageHelper helper;		
		List<Guard> guards;
		String subject;
		String text;
		SimpleDateFormat dateformat;
		
		dateformat=new SimpleDateFormat("dd-mm-yyyy hh:mm:ss");
		
		subject="Alerta de " +  mobile.getVictim().getName()  + " " + mobile.getVictim().getLastname();
		

		
		message = sender.createMimeMessage();
		helper = new MimeMessageHelper(message);
		
		for (int i=0;i<mobile.getVictim().getGuards().size();i++) {
			
			text="Hola<br>" + mobile.getVictim().getName()  + " " + mobile.getVictim().getLastname() + " Ha sido forzado/a a apagar la aplicación mirukuzuno y posiblemente a apagar el móvil.<br>";
			if (coordinate!=null) {
				
				
				
				text=text + "Su última localización registrada es a las " + dateformat.format(coordinate.getDatetime())  +" y su ubicación es <a href=\"http://maps.google.com/maps?q="+ coordinate.getLat() +"," + coordinate.getLng() +"\">http://maps.google.com/maps?q="+ coordinate.getLat() +"," + coordinate.getLng() +  "</a><br>";
				
				
				
			}
			else {

				text=text + "Pero no tenemos ninguna localización de donde puede estar.<br>";

				
				
			}
			
			text=text +"Usa la siguiente URL: <a href=\""+ URL + mobile.getVictim().getGuards().get(i).getToken() + "\">"+ URL + mobile.getVictim().getGuards().get(i).getToken() +"</a> para tener más información de lo que pasa.<br>";
		
		
		
		
		try {
			helper.setTo(mobile.getVictim().getGuards().get(i).getEmail());
			helper.setSubject(subject);
			helper.setText(text,true);
			sender.send(message);
		} catch (MessagingException e) {
			
		}
		
		}
		
		
	}

	@Override
	public void noSignal(Mobile mobile, Coordinate coordinate) {
		// TODO Auto-generated method stub
		
		
		MimeMessage message;
		MimeMessageHelper helper;		
		List<Guard> guards;
		String subject;
		String text;
		SimpleDateFormat dateformat;
		
		dateformat=new SimpleDateFormat("dd-mm-yyyy hh:mm:ss");
		
		subject="Alerta de " +  mobile.getVictim().getName()  + " " + mobile.getVictim().getLastname();
		

		
		
		message = sender.createMimeMessage();
		helper = new MimeMessageHelper(message);
		
		for (int i=0;i<mobile.getVictim().getGuards().size();i++) {
			
			
			text="Hola<br>" + mobile.getVictim().getName()  + " " + mobile.getVictim().getLastname() + " No se recibe señal de su móvil desde hace 2 minutos.<br>";
			if (coordinate!=null) {
				
				
				
				text=text + "Su última localización registrada es a las " + dateformat.format(coordinate.getDatetime())  +" y su ubicación es <a href=\"http://maps.google.com/maps?q="+ coordinate.getLat() +"," + coordinate.getLng() +"\">http://maps.google.com/maps?q="+ coordinate.getLat() +"," + coordinate.getLng() +  "</a><br>";
				
				
				
			}
			else {

				text=text + "Pero no tenemos ninguna localización de donde puede estar.<br>";

				
				
			}
			
			text=text +"Usa la siguiente URL: <a href=\""+ URL + mobile.getVictim().getGuards().get(i).getToken() + "\">"+ URL + mobile.getVictim().getGuards().get(i).getToken() +"</a> para tener más información de lo que pasa.<br>";
	
		
		try {
			helper.setTo(mobile.getVictim().getGuards().get(i).getEmail());
			helper.setSubject(subject);
			helper.setText(text,true);
			sender.send(message);
		} catch (MessagingException e) {
			
		}
		
		}
		
		
		
	}

	@Override
	public void bateryLow(Mobile mobile) {
		// TODO Auto-generated method stub

		
		MimeMessage message;
		MimeMessageHelper helper;		
		List<Guard> guards;
		String subject;
		String text;
		SimpleDateFormat dateformat;
		
		dateformat=new SimpleDateFormat("dd-mm-yyyy hh:mm:ss");
		
		subject="Alerta de " +  mobile.getVictim().getName()  + " " + mobile.getVictim().getLastname();
		

		
		
		message = sender.createMimeMessage();
		helper = new MimeMessageHelper(message);
		
		for (int i=0;i<mobile.getVictim().getGuards().size();i++) {
			
			text="Hola<br>" + mobile.getVictim().getName()  + " " + mobile.getVictim().getLastname() + " tiene la batería del movil por deajo del 5%<br>";
			
			
			text=text +"Usa la siguiente URL: <a href=\""+ URL + mobile.getVictim().getGuards().get(i).getToken() + "\">"+ URL + mobile.getVictim().getGuards().get(i).getToken() +"</a> para tener más información de lo que pasa.<br>";
	
		
		
		try {
			helper.setTo(mobile.getVictim().getGuards().get(i).getEmail());
			helper.setSubject(subject);
			helper.setText(text,true);
			sender.send(message);
		} catch (MessagingException e) {
			
		}
		
		}
		
		
		
	}

}
