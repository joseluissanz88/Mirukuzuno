package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

public interface ConfigService {

	
	public String getKey(String key,String defaultdata);
	public void setKey(String key,String data);
	public void deleteKey(String key);
	
	
	
}
