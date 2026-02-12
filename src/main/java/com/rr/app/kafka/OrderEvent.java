package com.rr.app.kafka;

// Serializable is a marker interface in Java that indicates a class can be converted into a byte stream (serialized)
// and reconstructed back into an object (deserialized).
import java.io.Serializable;

/* A record is a class that automatically generates:
Constructor - accepts all fields as parameters
Getter methods - for each field
equals() method - compares all fields
hashCode() method - based on all fields
toString() method - shows class name and field values
 */
public record OrderEvent(String orderId, String status) implements Serializable {
}
