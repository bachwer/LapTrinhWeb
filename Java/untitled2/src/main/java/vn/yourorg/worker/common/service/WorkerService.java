package vn.yourorg.worker.common.service;

import vn.yourorg.worker.common.model.Worker;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface WorkerService extends Remote {
    Long addWorker(Worker w) throws RemoteException;
    List<Worker> findWorkers(String province, Integer fromY, Integer toY, Double minS, Double maxS) throws RemoteException;
    boolean updateWorker(Worker w) throws RemoteException;
    boolean deleteWorker(Long id) throws RemoteException;
}