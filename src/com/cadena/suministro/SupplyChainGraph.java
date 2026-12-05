package com.cadena.suministro;

import java.util.*;

public class SupplyChainGraph {
    private final Map<String,List<Edge>> adjacency = new LinkedHashMap<>();
    public void addVertex(String v){adjacency.putIfAbsent(v,new ArrayList<>());}
    public boolean removeVertex(String v){if(!adjacency.containsKey(v))return false; adjacency.remove(v); adjacency.values().forEach(es->es.removeIf(e->e.to().equals(v))); return true;}
    public void addConnection(String from,String to,double km){addVertex(from);addVertex(to); if(!isDirectlyConnected(from,to)) adjacency.get(from).add(new Edge(to,km));}
    public boolean removeConnection(String from,String to){List<Edge> es=adjacency.get(from);return es!=null&&es.removeIf(e->e.to().equals(to));}
    public List<String> neighbors(String v){return adjacency.getOrDefault(v,List.of()).stream().map(Edge::to).toList();}
    public boolean isDirectlyConnected(String from,String to){return adjacency.getOrDefault(from,List.of()).stream().anyMatch(e->e.to().equals(to));}
    public int outDegree(String v){return adjacency.getOrDefault(v,List.of()).size();}
    public int inDegree(String v){int count=0;for(List<Edge> es:adjacency.values())for(Edge e:es)if(e.to().equals(v))count++;return count;}
    public List<String> bfs(String start){List<String> out=new ArrayList<>();Set<String> seen=new HashSet<>();Queue<String> q=new ArrayDeque<>();if(!adjacency.containsKey(start))return out;q.add(start);seen.add(start);while(!q.isEmpty()){String v=q.remove();out.add(v);for(Edge e:adjacency.get(v))if(seen.add(e.to()))q.add(e.to());}return out;}
    public List<String> dfs(String start){List<String> out=new ArrayList<>();Set<String> seen=new HashSet<>();dfs(start,seen,out);return out;}
    private void dfs(String v,Set<String>s,List<String>o){if(!adjacency.containsKey(v)||!s.add(v))return;o.add(v);for(Edge e:adjacency.get(v))dfs(e.to(),s,o);}
    public String shortestPath(String start,String target){Map<String,Double>d=new HashMap<>();Map<String,String>prev=new HashMap<>();adjacency.keySet().forEach(v->d.put(v,Double.POSITIVE_INFINITY));d.put(start,0.0);PriorityQueue<String>pq=new PriorityQueue<>(Comparator.comparingDouble(d::get));pq.add(start);while(!pq.isEmpty()){String v=pq.remove();for(Edge e:adjacency.getOrDefault(v,List.of())){double nd=d.get(v)+e.distance();if(nd<d.get(e.to())){d.put(e.to(),nd);prev.put(e.to(),v);pq.remove(e.to());pq.add(e.to());}}}if(!d.containsKey(target)||Double.isInfinite(d.get(target)))return "No existe ruta";LinkedList<String> path=new LinkedList<>();for(String v=target;v!=null;v=prev.get(v))path.addFirst(v);return String.join(" -> ",path)+" ("+String.format("%.1f km",d.get(target))+")";}
    public void print(){adjacency.forEach((v,es)->System.out.println(v+" -> "+es.stream().map(e->e.to()+" ("+e.distance()+" km)").toList()));}
    public Set<String> vertices(){return adjacency.keySet();}
}
