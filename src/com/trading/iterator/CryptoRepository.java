package com.trading.iterator;

import java.util.ArrayList;
import java.util.List;

public class CryptoRepository implements Container {
    private List<String> cryptos;

    public CryptoRepository() {
        cryptos = new ArrayList<>();
        cryptos.add("BTC");
        cryptos.add("ETH");
        cryptos.add("SOL");
        cryptos.add("DOGE");
    }

    @Override
    public Iterator getIterator() {
        return new CryptoIterator();
    }

    private class CryptoIterator implements Iterator {
        int i = 0;

        @Override
        public boolean hasNext() {
            return i < cryptos.size();
        }

        @Override
        public Object next() {
            if (this.hasNext()) {
                return cryptos.get(i++);
            }
            return null;
        }
    }
}