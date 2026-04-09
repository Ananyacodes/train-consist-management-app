public class GoodsBogie {
    private String type;
    private String cargo;

    public GoodsBogie(String type) {
        this.type = type;
        this.cargo = null;
    }

    public void assignCargo(String cargo) {
        if ("Rectangular".equals(type) && "Petroleum".equals(cargo)) {
            throw new CargoSafetyException("Unsafe assignment: Petroleum cannot be assigned to Rectangular bogie");
        }
        this.cargo = cargo;
    }

    public String getType() {
        return type;
    }

    public String getCargo() {
        return cargo;
    }

    @Override
    public String toString() {
        return "GoodsBogie{" +
                "type='" + type + '\'' +
                ", cargo='" + cargo + '\'' +
                '}';
    }
}