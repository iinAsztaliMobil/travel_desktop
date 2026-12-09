package com.example;

import java.util.ArrayList;
import java.util.List;

import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;


public class AttractionRepository implements Repository {
    private static final String URL = "http://localhost:8000/api/destinations";

    @Override
    public List<Attraction> getAll() {
        ResClient client = new ResClient();
        String json = client.get(URL);

        AttractionResponse response = ResConvert.toObject(json, AttractionResponse.class);
        if (response.success){return response.data;}
        return new ArrayList<>();

    }


}