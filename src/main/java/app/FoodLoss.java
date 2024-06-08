package app;

public class FoodLoss {
    public String m49Code;
    public String country;
    public String region;
    public String cpc_code;
    public String commodity;
    public String year;
    public String loss_percentage;
    public String activity;
    public String food_supply_stage;
    public String cause_of_loss;

    public FoodLoss() {}

    public FoodLoss(String m49Code, String country, String region, String cpc_code, String commodity, String year, String loss_percentage, String activity, String food_supply_stage, String cause_of_loss) {
        this.m49Code = m49Code;
        this.country = country;
        this.region = region;
        this.cpc_code = cpc_code;
        this.commodity = commodity;
        this.year = year;
        this.loss_percentage = loss_percentage;
        this.activity = activity;
        this.food_supply_stage = food_supply_stage;
        this.cause_of_loss = cause_of_loss;
    }
    
    public void setM49Code(String m49Code) {
       this.m49Code = m49Code;
    }
     
    public void setCountry(String country) {
       this.country = country;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setCPC(String cpc_code) {
        this.cpc_code = cpc_code;
    }

    public void setcommodity(String commodity) {
        this.commodity = commodity;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setLossPercentage(String loss_percentage) {
        this.loss_percentage = loss_percentage;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public void setFoodSupplyStage(String food_supply_stage) {
        this.food_supply_stage = food_supply_stage;
    }

    public void setCauseOfLoss(String cause_of_loss) {
        this.cause_of_loss = cause_of_loss;
    }

    public String getM49Code() {
       return m49Code;
    }
     
    public String getCountry() {
       return country;
    }

    public String getRegion() {
        return region;
    }

    public String getCPC() {
        return cpc_code;
    }

    public String getcommodity() {
        return commodity;
    }

    public String getYear() {
        return year;
    }

    public String getLossPercentage() {
        return loss_percentage;
    }

    public String getActivity() {
        return activity;
    }

    public String getFoodSupplyStage() {
        return food_supply_stage;
    }

    public String getCauseOfLoss() {
        return cause_of_loss;
    }

}

