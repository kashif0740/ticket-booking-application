package org.example.services;

import org.example.entities.Train;

import java.util.List;
import java.util.stream.Collectors;

public class TrainService
{
    public List<Train> searchTrains(String source, String destination){
        //try{
            return trainList.stream()
                    .filter(train -> validTrain(train,source,destination))
                    .collect(Collectors.toList());
//        }catch (Exception ex){
//            System.out.println("Error in searchTrains: " + ex.getMessage());
//            return null;
//        }
    }
    private boolean validTrain(Train train, String source, String destination) {
        List<String> stationList = train.getStations();
        int sourceIndex = stationList.indexOf(source.toLowerCase());
        int destinationIndex = stationList.indexOf(destination.toLowerCase());

        //try{
            return  sourceIndex != -1
                    && destinationIndex != -1
                    && sourceIndex < destinationIndex;
//        }catch (Exception e){
//            System.out.println("Error in validTrain: " + e.getMessage());
//            return false;
//        }
    }
}
