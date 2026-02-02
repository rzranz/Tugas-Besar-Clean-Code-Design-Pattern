package com.trading.iterator;

public class StockRepository implements Container {
    public String[] stocks; 
    int index = 0;

    public StockRepository() {
        stocks = new String[5];
        addItem("BBCA");
        addItem("TLKM");
        addItem("ASII");
    }

    public void addItem(String name) {
        if (index < stocks.length) {
            stocks[index] = name;
            index++;
        }
    }

    @Override
    public Iterator getIterator() {
        return new StockIterator();
    }

    private class StockIterator implements Iterator {
        int i = 0;

        @Override
        public boolean hasNext() {
            return i < stocks.length && stocks[i] != null;
        }

        @Override
        public Object next() {
            if (this.hasNext()) {
                return stocks[i++];
            }
            return null;
        }
    }
}