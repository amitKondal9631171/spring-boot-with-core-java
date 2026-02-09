package capgemini.collections.map;

import java.util.Objects;

public class CustomObjectForHashKey {
    private String name;
    private int id;
    private String department;

    @Override
    public int hashCode() {

        int hash = Objects.hash(name, id, department); //Use Objects.hash() (Simple and Clean)

            hash = hashCodeManual(); // same logic like Objects.hash() (Manual, Faster)


        return hash;
    }

    private int defaultObjectsHashMethod(){
        return Objects.hash(name, id, department); //Use Objects.hash() (Simple and Clean)
    }


    //👉 Fields used in equals & hashCode should be immutable.
    //  HashMap correctness depends on consistent equals and hashCode; keys should be immutable.
    /**
     * Because key should be based on stable identity.
     * If you include name and someone updates it after insertion → hash changes → map loses track.
     */

    /**
     *   @Override
     *     public boolean equals(Object o) {
     *         if (this == o) return true;
     *         if (!(o instanceof Employee)) return false;
     *         Employee that = (Employee) o;
     *         return empId == that.empId;
     *     }
     *
     *     @Override
     *     public int hashCode() {
     *         return Objects.hash(empId);
     *     }
     * @return
     */
    public int hashCodeManual() {
        int result = 17;
        result = 31 * result + id;
        result = 31 * result + (name == null ? 0 : name.hashCode());
        result = 31 * result + (department == null ? 0 : department.hashCode());
        return result;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CustomObjectForHashKey other = (CustomObjectForHashKey) obj;
        return id == other.id &&
                Objects.equals(name, other.name) &&
                Objects.equals(department, other.department);
    }
}
