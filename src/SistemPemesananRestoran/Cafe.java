package SistemPemesananRestoran;

import java.util.ArrayList;

public class Cafe {
    private ArrayList<MenuItem> menu;
    private Order order;

    Cafe(ArrayList<MenuItem> menu, Order order){
        this.menu = menu;
        this.order = order;
    }

    //membuat method add menu item
    public void addMenuItem(MenuItem item){
        menu.add(item);
    }

    //membuat method show menu
    public void showMenu(){
        for(MenuItem m : menu){
            System.out.println(m.getName());
        }
    }

    //membuat method tambah pesanan
    public void selectMenu(int index, MenuItem item) {
        if (index >= 0 && index < menu.size()) {
            menu.add(index, item);
            System.out.println("Item " + item.getName() + " Berhasil ditambahkan dari cart" +
                    " index : " + index + ".");
        } else {
            System.out.println("Index tidak valid.");

        }
    }

    public void selectMenu(int index) {
        if (index >= 0 && index < menu.size()) {
            MenuItem selected = menu.get(index);
            order.addItem(selected);
            System.out.println("Item " + selected.getName() + " berhasil ditambahkan ke pesanan.");
        } else {
            System.out.println("Index tidak valid.");
        }
    }


}
