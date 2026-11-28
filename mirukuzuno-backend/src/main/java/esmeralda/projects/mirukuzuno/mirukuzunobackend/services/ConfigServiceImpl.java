package esmeralda.projects.mirukuzuno.mirukuzunobackend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Config;
import esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories.ConfigRepository;

@Service
public class ConfigServiceImpl implements ConfigService {

	
	@Autowired
	private ConfigRepository configrepo;
	
	@Transactional(readOnly = true)
	@Override
	public String getKey(String key, String defaultdata) {
		// TODO Auto-generated method stub
		
		Config config;
		String retval;
		retval=defaultdata;
		
		config=this.configrepo.findByKey(key).orElse(null);
		if (config!=null) {
			
			retval=config.getData();
			
		}
		
		
		
		
		return retval;
	}
	
	@Transactional
	@Override
	public void setKey(String key, String data) {
		// TODO Auto-generated method stub

		Config config;
		
		config=this.configrepo.findByKey(key).orElse(null);
		if (config==null) {
			
	
			config=new Config();
			config.setKey(key);
			
			
		}

	    config.setData(data);
	    this.configrepo.save(config);
	
	}

	@Transactional
	@Override
	public void deleteKey(String key) {
		// TODO Auto-generated method stub

		this.configrepo.deleteByKey(key);
		
	}

}
