package service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

public List<Product> getFirst3(){
    Page<Product> page = repo.findAll(PageRequest.of(0,3));
    return page.getContent();
}

public List<Product> getNext3(){
    Page<Product> page = repo.findAll(PageRequest.of(1,3));
    return page.getContent();
}