package dev.balak;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.concurrent.ConcurrentHashMap;
@SpringBootApplication
@RestController
public class Commerce {
 public static void main(String[] args){SpringApplication.run(Commerce.class,args);}
 private final ConcurrentHashMap<String,Integer> stock=new ConcurrentHashMap<>();
 record Item(int quantity){}
 @PutMapping("/inventory/{sku}") public Item set(@PathVariable String sku,@RequestBody Item item){
 if(item.quantity()<0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
 stock.put(sku,item.quantity());return item;}
 @PostMapping("/inventory/{sku}/reserve") public Item reserve(@PathVariable String sku,@RequestBody Item item){
 if(item.quantity()<=0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
 return new Item(stock.compute(sku,(k,v)->{if(v==null||v<item.quantity())throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient stock");return v-item.quantity();}));}
}