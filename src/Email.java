
public class Email {
	
	protected String senderName;
	protected String senderEmail;
	protected String to;
	protected String subject;
	protected String content;
	protected double score;
	
	public Email(String senderName, String senderEmail, String to, String subject, String content) {
		this.senderName = senderName;
		this.senderEmail = senderEmail;
		this.to = to;
		this.subject = subject;
		this.content = content;
	}

	public String getSenderName() {
		return senderName;
	}

	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}

	public String getSenderEmail() {
		return senderEmail;
	}

	public void setSenderEmail(String senderEmail) {
		this.senderEmail = senderEmail;
	}

	public String getTo() {
		return to;
	}

	public void setTo(String to) {
		this.to = to;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public double getScore() {
		return score;
	}

	public void setScore(double score) {
		this.score = score;
	}

}
