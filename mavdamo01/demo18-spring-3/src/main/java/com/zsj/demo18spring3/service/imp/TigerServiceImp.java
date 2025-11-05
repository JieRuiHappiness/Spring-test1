package com.zsj.demo18spring3.service.imp;

import com.zsj.demo18spring3.dao.api.TigerDao;
import com.zsj.demo18spring3.dao.imp.TigerDaoimp;
import com.zsj.demo18spring3.service.api.TigerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TigerServiceImp implements TigerService {
    @Autowired
    TigerDao tigerDao ;
    @Override
    public void updata(int tigerId, String name) {
        tigerDao.updata(tigerId,name);
    }
}
