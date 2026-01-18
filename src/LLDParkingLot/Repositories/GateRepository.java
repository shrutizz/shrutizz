package LLDParkingLot.Repositories;

import LLDParkingLot.Models.Enums.GateStatus;
import LLDParkingLot.Models.Enums.GateType;
import LLDParkingLot.Models.Gate;
import LLDParkingLot.Models.Operator;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class GateRepository {
    private Map<Long, Gate> gates = new HashMap<>();

    public Optional<Gate> findGateById(Long id) {
        Gate gate = new Gate(); Operator operator = new Operator(); operator.setName("Ashok"); operator.setEmpId(1001);
        gate.setGateStatus(GateStatus.OPERATING);
        gate.setGateType(GateType.ENTRY_GATE);
        gate.setCurrentOperator(operator); gate.setGateNumber(1); gate.setId(id);
        gates.put(123L,gate);
        System.out.println(gates.containsKey(123L));
        if (gates.containsKey(id)) {
            return Optional.of(gates.get(id));
        }
        return Optional.empty();
    }
}
