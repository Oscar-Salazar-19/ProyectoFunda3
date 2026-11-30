public class OperacionesBancarias {
        private int id;
        private String tipo;
        private double monto;
        private String estado;

        public OperacionesBancarias(int id, String tipo, double monto) {
            this.id = id;
            this.tipo = tipo;
            this.monto = monto;
            this.estado = "Pendiente";
        }

        public int getId() { return id; }
        public String getTipo() { return tipo; }
        public double getMonto() { return monto; }
        public String getEstado() { return estado; }
        public void setEstado(String estado) { this.estado = estado; }

        @Override
        public String toString() {
            return String.format("ID: %d | %-9s | Monto: $%.2f | Estado: %s", id, tipo, monto, estado);
        }
    }

