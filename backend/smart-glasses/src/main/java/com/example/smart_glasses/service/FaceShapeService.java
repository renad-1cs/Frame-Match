package com.example.smart_glasses.service;

import com.example.smart_glasses.ResourceNotFoundException;
import com.example.smart_glasses.entity.FaceShape;
import com.example.smart_glasses.repository.FaceShapeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FaceShapeService {

    private final FaceShapeRepository faceShapeRepository;

    public FaceShapeService(FaceShapeRepository faceShapeRepository) {
        this.faceShapeRepository = faceShapeRepository;
    }

    public List<FaceShape> getAllFaceShapes() {
        return faceShapeRepository.findAll();
    }

    public FaceShape getFaceShapeById(Integer id) {
        return faceShapeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Face shape not found with id: " + id));
    }

    public FaceShape saveFaceShape(FaceShape faceShape) {
        return faceShapeRepository.save(faceShape);
    }

    public void deleteFaceShape(Integer id) {
        if (!faceShapeRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Face shape not found with id: " + id);
        }

        faceShapeRepository.deleteById(id);
    }
}