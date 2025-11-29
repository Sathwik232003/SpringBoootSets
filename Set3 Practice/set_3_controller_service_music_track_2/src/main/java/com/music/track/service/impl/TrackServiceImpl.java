package com.music.track.service.impl;

import com.music.track.dto.TrackRequest;
import com.music.track.model.Track;
import com.music.track.repository.TrackRepository;
import com.music.track.service.TrackService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackServiceImpl implements TrackService {
	@Autowired
	TrackRepository repo;
	
    @Override
    public Track createTrack(TrackRequest trackRequest) {
    	Track track = new Track();
    	track.setAlbumName(trackRequest.albumName());
    	track.setTitle(trackRequest.title());
    	track.setPlayCount(trackRequest.playCount());
    	track.setReleaseDate(trackRequest.releaseDate());
        return repo.save(track);
    }
    @Override
    public List<Track> getAllTracks() {
        return repo.findAll();
    }

    @Override
    public boolean deleteTrack(Long trackId) {
    	if(!repo.findById(trackId).isEmpty()) {
    		repo.deleteById(trackId);
    		return true;
    	}
    	return false;
    }

    @Override
    public List<Track> sortedTracks() {
        return null;
    }
}
