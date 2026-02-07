
public class PrintJob implements Comparable<PrintJob> {
	Integer finalp;
	String name;
	int priority;
	int pages;
	String job;
	double cost;
	public PrintJob(String name, Integer priority, Integer pages, String job) {
		this.finalp = priority * pages;
		this.name = name;
		this.priority = priority;
		this.pages = pages;
		this.job = job;
		if (this.job.compareTo("O") == 0) {
			this.cost = OutsidePrintJob.getCost(pages);
		}

	}

	@Override
	public int compareTo(PrintJob o) {
		return this.finalp.compareTo(o.finalp);
	}
}
