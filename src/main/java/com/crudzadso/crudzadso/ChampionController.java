package com.crudzadso.crudzadso;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.HashMap;

@RestController
public class ChampionController {

    // DATABASE
    ArrayList<HashMap<String, String>> championsList = new ArrayList<>();



    // GET ALL
    @GetMapping("/champions")
    public ArrayList<HashMap<String, String>> getAllChampions() {
        return championsList;
    }



    // GET BY ID
    @GetMapping("/champions/{id}")
    public HashMap<String, String> getChampionById(@PathVariable String id) {
        for (HashMap<String, String> champ : championsList) {
            if (champ.get("id").equals(id)) {
                return champ;
            }
        }
        HashMap<String, String> responseNotFound = new HashMap<>();
        responseNotFound.put("Status_Code", "204");
        responseNotFound.put("Name_Code", "No Content");
        responseNotFound.put("Message", "This champion ID does not exist");
        return responseNotFound;
    }



    // POST SINGLE CHAMPION
    @PostMapping("/champions")
    public HashMap<String, String> createChampion(@RequestBody HashMap<String, String> inputChampion) {
        HashMap<String, String> newChampion = new HashMap<>();
        newChampion.put("id", String.valueOf(championsList.size() + 1));
        newChampion.put("name", inputChampion.get("name"));
        newChampion.put("role", inputChampion.get("role"));
        newChampion.put("difficulty", inputChampion.get("difficulty"));
        newChampion.put("region", inputChampion.get("region"));

        championsList.add(newChampion);
        return newChampion;
    }



    // POST MULTIPLE CHAMPIONS
    @PostMapping("/championsList")
    public ArrayList<HashMap<String, String>> createChampionList(@RequestBody ArrayList<HashMap<String, String>> champPostList) {
        for (HashMap<String, String> champ : champPostList) {
            HashMap<String, String> newChampion = new HashMap<>();
            newChampion.put("id", String.valueOf(championsList.size() + 1));
            newChampion.put("name", champ.get("name"));
            newChampion.put("role", champ.get("role"));
            newChampion.put("difficulty", champ.get("difficulty"));
            newChampion.put("region", champ.get("region"));
            championsList.add(newChampion);
        }
        return championsList;
    }



    // PUT
    @PutMapping("/champions/{id}")
    public HashMap<String, String> updateChampion(@PathVariable String id, @RequestBody HashMap<String, String> inputChampion) {
        HashMap<String, String> responseOk = new HashMap<>();
        responseOk.put("Status_Code", "200");
        responseOk.put("Name_Code", "OK");
        responseOk.put("Message", "Champion successfully updated");

        for (HashMap<String, String> champ : championsList) {
            if (champ.get("id").equals(id)) {
                champ.put("name", inputChampion.get("name"));
                champ.put("role", inputChampion.get("role"));
                champ.put("difficulty", inputChampion.get("difficulty"));
                champ.put("region", inputChampion.get("region"));
                return responseOk;
            }
        }
        HashMap<String, String> responseNotFound = new HashMap<>();
        responseNotFound.put("Status_Code", "204");
        responseNotFound.put("Name_Code", "No Content");
        responseNotFound.put("Message", "This champion ID does not exist");
        return responseNotFound;
    }



    // PATCH
    @PatchMapping("/champions/{id}")
    public HashMap<String, String> partialUpdateChampion(@PathVariable String id, @RequestBody HashMap<String, String> inputChampion) {
        HashMap<String, String> responseOk = new HashMap<>();
        responseOk.put("Status_Code", "200");
        responseOk.put("Name_Code", "OK");
        responseOk.put("Message", "Champion partially updated successfully");

        for (HashMap<String, String> champ : championsList) {
            if (champ.get("id").equals(id)) {
                if (inputChampion.containsKey("name")) champ.put("name", inputChampion.get("name"));
                if (inputChampion.containsKey("role")) champ.put("role", inputChampion.get("role"));
                if (inputChampion.containsKey("difficulty")) champ.put("difficulty", inputChampion.get("difficulty"));
                if (inputChampion.containsKey("region")) champ.put("region", inputChampion.get("region"));
                return responseOk;
            }
        }
        HashMap<String, String> responseNotFound = new HashMap<>();
        responseNotFound.put("Status_Code", "204");
        responseNotFound.put("Name_Code", "No Content");
        responseNotFound.put("Message", "This champion ID does not exist");
        return responseNotFound;
    }



    // DELETE
    @DeleteMapping("/champions/{id}")
    public HashMap<String, String> deleteChampion(@PathVariable String id) {
        HashMap<String, String> responseOk = new HashMap<>();
        responseOk.put("Status_Code", "200");
        responseOk.put("Name_Code", "OK");
        responseOk.put("Message", "Champion successfully deleted");

        for (HashMap<String, String> champ : championsList) {
            if (champ.get("id").equals(id)) {
                championsList.remove(champ);
                return responseOk;
            }
        }
        HashMap<String, String> responseNotFound = new HashMap<>();
        responseNotFound.put("Status_Code", "204");
        responseNotFound.put("Name_Code", "No Content");
        responseNotFound.put("Message", "This champion ID does not exist");
        return responseNotFound;
    }
}
