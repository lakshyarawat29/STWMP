package main.java.com.lakshya.taskmanager.domain.base;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public abstract class BaseEntity {
    private final UUID id;
    private final Instant createdAt;

    protected BaseEntity(){
        this.id = UUID.randomUUID();
        this.createdAt = Instant.now();
    }

    public UUID getId(){
        return id;
    }

    public Instant getCreatedAt(){
        return createdAt;
    }

    public boolean equals(Object o){
        if(this == o)return true;
        if(!(o instanceof BaseEntity))return false;
        BaseEntity that = (BaseEntity)o;
        return id.equals(that.id);
    }

    public int hashCode(){
        return Objects.hash(id);
    }
}
