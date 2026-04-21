package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class MetierImpl implements IMetier {
    
    // Injection de dépendances via Autowired
    @Autowired
    @Qualifier("dao")
    private IDao dao;

    @Override
    public double calcul() {
        double d = dao.getData();
        double res = d * 5 / 0.5;
        return res;
    }

    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
