package org.arinfo.easystation.features.core.service;


import org.arinfo.easystation.features.core.entities.ApplicationConst;
import org.arinfo.easystation.features.core.exception.CoreException;

public abstract class CoreService {
    public abstract ApplicationConst getApplicationConst() throws CoreException;

    public abstract ApplicationConst saveApplicationConst(ApplicationConst applicationConst);
}
