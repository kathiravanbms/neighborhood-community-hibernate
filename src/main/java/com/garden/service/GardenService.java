package com.garden.service;

import java.time.LocalDate;

import com.garden.bean.Gardener;
import com.garden.bean.PlotTaskRow;
import com.garden.dao.GardenerDAO;
import com.garden.dao.PlotTaskDAO;
import com.garden.util.ActiveAllocationsOrPendingTasksException;
import com.garden.util.PlotAllocationConflictException;
import com.garden.util.ValidationException;

public class GardenService {

    private GardenerDAO gardenerDAO = new GardenerDAO();
    private PlotTaskDAO plotDAO = new PlotTaskDAO();

    
    public boolean registerNewGardener(Gardener g) throws Exception {

        if (g == null || g.getGardenerId() == null || g.getFullName() == null)
            throw new ValidationException("Invalid gardener data");

        if (gardenerDAO.findGardener(g.getGardenerId()) != null)
            throw new ValidationException("Gardener already exists");

        g.setStatus("ACTIVE");

        return gardenerDAO.insertGardener(g);
    }

   
    public boolean allocatePlotToGardener(
            String gardenerId,
            String plotNo,
            String season,
            LocalDate start,
            LocalDate end) throws Exception {

        
        if (plotDAO.hasOverlappingAllocation(plotNo, start, end))
            throw new PlotAllocationConflictException();

        Gardener gardener = gardenerDAO.findGardener(gardenerId);
        if (gardener == null)
            throw new ValidationException("Gardener not found");

        PlotTaskRow task = new PlotTaskRow();
        task.setGardener(gardener);
        task.setServiceType("PLOT_ALLOCATION");
        task.setPlotNo(plotNo);
        task.setSeasonName(season);
        task.setAllocationStartDate(start);
        task.setAllocationEndDate(end);
        task.setTaskStatus("PENDING");

        return plotDAO.insertPlotTask(task);
    }

    
    public boolean removeGardener(String gardenerId, LocalDate refDate)
            throws Exception {

        if (plotDAO.hasActiveAllocations(gardenerId, refDate) ||
            plotDAO.hasPendingTasks(gardenerId))
            throw new ActiveAllocationsOrPendingTasksException();

        return gardenerDAO.deleteGardener(gardenerId);
    }
}