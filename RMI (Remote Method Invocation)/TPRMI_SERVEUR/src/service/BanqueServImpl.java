package service;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;

public class BanqueServImpl extends UnicastRemoteObject implements EbanqueRemote {

    public BanqueServImpl() throws RemoteException {
        super();
    }

    @Override
    public double conversion(double mt) throws RemoteException {
        return 3.5*mt;
    }

    @Override
    public Date getServerDate() throws RemoteException {
        return new Date();
    }
}
