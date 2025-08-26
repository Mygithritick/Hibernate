package manytoone;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Actors {

		@Id
		private String alliasName;
		private String name;
		public String getAlliasName() {
			return alliasName;
		}
		public void setAlliasName(String alliasName) {
			this.alliasName = alliasName;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public Actors() {
			super();
		}
		public Actors(String alliasName, String name) {
			super();
			this.alliasName = alliasName;
			this.name = name;
		}
		@Override
		public String toString() {
			return "Actors [alliasName=" + alliasName + ", name=" + name + "]";
		}
		

	

}
