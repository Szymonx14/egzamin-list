package com.example.egzaminlist;

public class Todo {
    public class Todo {
        private String nazwa;
        private boolean czyWykonane;
        private byte priorytet;

        public Todo(String nazwa, byte priorytet) {
            this.nazwa = nazwa;
            this.priorytet = priorytet;
            czyWykonane = false;
        }

        public String getNazwa() {
            return nazwa;
        }

        public boolean isCzyWykonane() {
            return czyWykonane;
        }

        public byte getPriorytet() {
            return priorytet;
        }

        public void setCzyWykonane(boolean czyWykonane) {
            this.czyWykonane = czyWykonane;
        }

        @Override
        public String toString() {
            return "Todo{" +
                    "nazwa='" + nazwa + '\'' +
                    ", czyWykonane=" + czyWykonane +
                    ", priorytet=" + priorytet +
                    '}';
        }
    }

}
