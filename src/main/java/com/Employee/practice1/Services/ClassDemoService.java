package com.Employee.practice1.Services;

import com.Employee.practice1.Repositories.Class1Repository;
import com.Employee.practice1.Repositories.Class2Repository;
import com.Employee.practice1.Repositories.Class3Repository;
import com.Employee.practice1.Repositories.Class4Repository;
import org.springframework.stereotype.Service;

@Service
public class ClassDemoService {

    private final Class1Repository class1Repository;
    private final Class2Repository class2Repository;
    private final Class3Repository class3Repository;
    private final Class4Repository class4Repository;

    public ClassDemoService( Class1Repository class1Repository, Class2Repository class2Repository, Class3Repository class3Repository, Class4Repository class4Repository) {
        this.class1Repository = class1Repository;
        this.class2Repository = class2Repository;
        this.class3Repository = class3Repository;
        this.class4Repository = class4Repository;
    }



}


