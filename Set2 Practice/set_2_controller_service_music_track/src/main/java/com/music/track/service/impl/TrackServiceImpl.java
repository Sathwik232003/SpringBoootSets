package com.music.track.service.impl;

import com.music.track.dto.TrackRequest;
import com.music.track.model.Track;
import com.music.track.repository.TrackRepository;
import com.music.track.service.TrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class TrackServiceImpl implements TrackService {
    private final TrackRepository trackRepository;

    @Autowired
    public TrackServiceImpl(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    @Override
    public Track createTrack(TrackRequest trackRequest) {
    	Track t = new Track();
    	t.setAlbumName(trackRequest.albumName());
    	t.setTitle(trackRequest.title());
    	t.setPlayCount(trackRequest.playCount());
    	t.setReleaseDate(trackRequest.releaseDate());
    	
        return trackRepository.save(t);
    }

    @Override
    public List<Track> getAllTracks() {
        return trackRepository.findAll();
    }

    @Override
    public boolean deleteTrack(Long trackId) {
    	Track t=trackRepository.findById(trackId).orElse(null);
    	if(t!=null) {
    		trackRepository.deleteById(trackId);
    		return true;
    	}
    	return false;
    }

    @Override
    public Track getTracksByTitle(String title)  {
        return trackRepository.findByTitle(title);
    }

	@Override
	public Track findById(Long Id) {
		return trackRepository.findById(Id).orElse(null);
	}

}
