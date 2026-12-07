package com.collection.hash2;

public class Link {
	String name;
	String adds;
	public Link(String name, String adds) {
		super();
		this.name = name;
		this.adds = adds;
	}
	@Override
	public boolean equals(Object obj) {
		Link link =(Link) obj;
		return link.name.equals(this.name) & link.adds.equals(this.adds);
	}
	@Override
	public int hashCode() {
		return this.name.hashCode()+this.adds.hashCode();
	}

}
