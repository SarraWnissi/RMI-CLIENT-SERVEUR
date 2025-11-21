import service.EbanqueRemote;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

public class ClientRMI
{
    public static void main(String[] args) {
        try {
            EbanqueRemote stub=
                    (EbanqueRemote)Naming.lookup("rmi://localhost:1099/BK")
                    ;
            System.out.println(stub.conversion(78));
            System.out.println (stub.getServerDate());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}