package com.safesignal;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@RestController @RequestMapping("/api")
public class IncidentController {
 private final Map<String,Incident> data=new ConcurrentHashMap<>();
 private final AtomicLong seq=new AtomicLong(200);
 public IncidentController(){
  add("USER-1001","Village C","Medical assistance","GPS: 10.72, 78.69","LOCAL RADIO","Team Assigned","Rescue Team Alpha");
  add("USER-1002","Village B","Food and water","Village B community centre","ONLINE","Received","Unassigned");
  add("USER-1003","Village A","Rescue / evacuation","GPS: 10.70, 78.67","ONLINE","Help in Progress","Rescue Team Bravo");
 }
 @GetMapping("/health") public Map<String,String> health(){return Map.of("status","UP","project","SafeSignal");}
 @GetMapping("/incidents") public List<Incident> all(){return data.values().stream().sorted(Comparator.comparing(Incident::createdAt).reversed()).toList();}
 @PostMapping("/incidents") @ResponseStatus(HttpStatus.CREATED)
 public Incident create(@RequestBody CreateRequest r){
  if(blank(r.userId())||blank(r.village())||blank(r.category())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"User ID, village and category required");
  String id="SS-"+seq.incrementAndGet();
  Incident x=new Incident(id,r.userId(),r.village(),r.category(),safe(r.location()),safe(r.details()),safe(r.mode()),"Received","Unassigned",Instant.now().toString());
  data.put(id,x);return x;
 }
 @PutMapping("/incidents/{id}") public Incident update(@PathVariable String id,@RequestBody UpdateRequest r){
  Incident x=data.get(id); if(x==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND);
  if(!Set.of("Received","Team Assigned","Help in Progress","Resolved").contains(r.status()))throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
  Incident y=new Incident(x.id(),x.userId(),x.village(),x.category(),x.location(),x.details(),x.mode(),r.status(),blank(r.team())?x.team():r.team(),x.createdAt());data.put(id,y);return y;
 }
 private void add(String u,String v,String c,String l,String m,String s,String t){String id="SS-"+seq.incrementAndGet();data.put(id,new Incident(id,u,v,c,l,"Sample presentation incident",m,s,t,Instant.now().minusSeconds(seq.get()*55).toString()));}
 private boolean blank(String s){return s==null||s.isBlank();} private String safe(String s){return s==null?"":s.trim();}
 public record CreateRequest(String userId,String village,String category,String location,String details,String mode){}
 public record UpdateRequest(String status,String team){}
 public record Incident(String id,String userId,String village,String category,String location,String details,String mode,String status,String team,String createdAt){}
}