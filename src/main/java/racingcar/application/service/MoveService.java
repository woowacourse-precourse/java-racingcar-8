package racingcar.application.service;

import racingcar.application.port.inbound.MoveUseCase;
import racingcar.application.port.outbound.MoveGenerator;
import racingcar.domain.car.*;
import racingcar.interfaces.adapter.outbound.DtoMapper;
import racingcar.interfaces.adapter.outbound.RaceResultDto;

import java.util.ArrayList;
import java.util.List;

public class MoveService implements MoveUseCase {
    private final MoveGenerator moveGenerator;
    private final MovePolicy movePolicy;
    private final DtoMapper dtoMapper;

    public MoveService(MoveGenerator moveGenerator, MovePolicy movePolicy, DtoMapper dtoMapper) {
        this.moveGenerator = moveGenerator;
        this.movePolicy = movePolicy;
        this.dtoMapper = dtoMapper;
    }

    @Override
    public RaceResultDto process(Cars cars, int tryCount) {
        List<List<Snapshot>> snapshots = new ArrayList<>();
        for (int i = 0; i < tryCount; i++) {
            cars.move(movePolicy, moveGenerator::generate);
            List<Snapshot> snapshot = cars.snapshot();
            snapshots.add(snapshot);
        }
        List<String> winners = cars.winners();
        RaceResult raceResult = new RaceResult(snapshots, winners);
        return dtoMapper.toDto(raceResult);
    }
}
