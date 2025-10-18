package vn.yourorg.worker.server.service.impl;

import vn.yourorg.worker.common.model.Worker;
import vn.yourorg.worker.common.service.WorkerService;
import vn.yourorg.worker.server.dao.WorkerDao;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.List;

public class WorkerServiceImpl extends UnicastRemoteObject implements WorkerService {
    private final WorkerDao dao = new WorkerDao();

    public WorkerServiceImpl() throws RemoteException {}

    @Override
    public Long addWorker(Worker w) throws RemoteException {
        try {
            return dao.insert(w);
        } catch (SQLException e) {
            throw new RemoteException("insert failed", e);
        }
    }

    @Override
    public List<Worker> findWorkers(String province, Integer fromY, Integer toY, Double minS, Double maxS) throws RemoteException {
        try {
            return dao.search(province, fromY, toY, minS, maxS);
        } catch (SQLException e) {
            throw new RemoteException("search failed", e);
        }
    }

    @Override
    public boolean updateWorker(Worker w) throws RemoteException {
        try {
            return dao.update(w);
        } catch (SQLException e) {
            throw new RemoteException("update failed", e);
        }
    }

    @Override
    public boolean deleteWorker(Long id) throws RemoteException {
        try {
            return dao.delete(id);
        } catch (SQLException e) {
            throw new RemoteException("delete failed", e);
        }
    }
}