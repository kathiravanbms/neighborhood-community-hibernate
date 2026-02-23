package com.garden.app;

import java.time.LocalDate;

import com.garden.bean.Gardener;
import com.garden.service.GardenService;
import com.garden.util.PlotAllocationConflictException;
import com.garden.util.ValidationException;

public class GardenMain {

    private static GardenService service = new GardenService();

    public static void main(String[] args) {

        System.out.println("--- Community Garden Management Console ---");

        try {
            Gardener g = new Gardener();
            g.setGardenerId("GD3001");
            g.setFullName("Meena Lakshmi");
            g.setHouseOrApartmentNo("Block C - 203");
            g.setStreetName("Sunshine Garden Street");
            g.setMobile("9001234567");
            g.setEmail("meena.lakshmi@example.com");
            g.setPreferredCategory("FRUITS");
            g.setStatus("ACTIVE");

            boolean registered = service.registerNewGardener(g);

            System.out.println(registered ?
                    "GARDENER REGISTERED SUCCESSFULLY" :
                    "GARDENER REGISTRATION FAILED");

        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }

        try {
            LocalDate start = LocalDate.now();
            LocalDate end = LocalDate.now().plusDays(90);

            boolean allocated = service.allocatePlotToGardener(
                    "GD3001",
                    "P30",
                    "Monsoon 2026",
                    start,
                    end
            );

            System.out.println(allocated ?
                    "PLOT ALLOCATED SUCCESSFULLY" :
                    "PLOT ALLOCATION FAILED");

        } catch (PlotAllocationConflictException e) {
            System.out.println("Allocation Conflict: " + e.getMessage());
        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }
    }
}