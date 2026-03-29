package com.autoit.server.InspectionApi.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.autoit.server.InspectionApi.dto.DeviceUpdateDTO;
import com.autoit.server.InspectionApi.dto.FactoryDTO;
import com.autoit.server.InspectionApi.dto.InstallDetailDTO;
import com.autoit.server.InspectionApi.dto.InstallUpdateDTO;
import com.autoit.server.InspectionApi.dto.MakeSnDTO;
import com.autoit.server.InspectionApi.dto.ModelDTO;
import com.autoit.server.InspectionApi.dto.ProjectDTO;
import com.autoit.server.InspectionApi.dto.VehicleTypeDTO;
import com.autoit.server.InspectionApi.dto.prod.ProdDayDTO;
import com.autoit.server.InspectionApi.dto.prod.ProdMainDTO;
import com.autoit.server.InspectionApi.dto.test.DeviceR3kDTO;
import com.autoit.server.InspectionApi.dto.test.TestItemListDTO;
import com.autoit.server.InspectionApi.dto.test.TestMainDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateListDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateMainDTO;
import com.autoit.server.InspectionApi.exception.DbDataNotFoundException;
import com.autoit.server.InspectionApi.exception.DuplicateNameException;
import com.autoit.server.InspectionApi.service.DbService;
import com.autoit.server.InspectionApi.util.Util;

import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//

@Slf4j
@RestController
public class HttpController {
    @Autowired
    private DbService dbService;

    // ------------------------------------------------------------------------------------------------//
    //
    // ------------------------------------------------------------------------------------------------//
    @Operation(summary = "공장 정보 수정", description = "FactoryDTO로 공장을 갱신합니다. 중복 이름이면 400과 메시지 본문을 반환합니다.")
    @PutMapping("/factory/update")
    public ResponseEntity<String> putFactory(@RequestBody FactoryDTO dto) {
        try {
            dbService.putFactory(dto);
        }

        catch (DuplicateNameException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        // catch (DbDataNotFoundException e)
        // {
        // // 로그 기록
        // // logger.error(e.getMessage(), e);
        // return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        // }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

    // ------------------------------------------------------------------------------------------------//
    //
    // ------------------------------------------------------------------------------------------------//
    @PutMapping("/project/update")
    public ResponseEntity<String> putProject(@RequestBody ProjectDTO dto) {
        try {
            dbService.putProject(dto);
        } catch (DuplicateNameException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        // catch (DbDataNotFoundException e)
        // {
        // // 로그 기록
        // // logger.error(e.getMessage(), e);
        // return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        // }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @PutMapping("/device/update")
    public ResponseEntity<String> putDeviceMain(@RequestBody DeviceUpdateDTO dto) {
        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DeiceUpdateDTO is NULL.");

        try {
            dbService.updateDeviceMain(dto);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

        return ResponseEntity.status(HttpStatus.OK).body("success");
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @GetMapping("/install/info")
    public ResponseEntity<String> getInstallInfo(@RequestParam int deviceId) {
        InstallUpdateDTO installUpdateDTO = new InstallUpdateDTO();
        try {
            installUpdateDTO = dbService.getInstallMain(deviceId);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

        return ResponseEntity.status(HttpStatus.OK).body(Util.getGson().toJson(installUpdateDTO));
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @PutMapping("/install/update")
    public ResponseEntity<String> putInstallMain(@RequestBody InstallUpdateDTO dto) {
        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DeiceUpdateDTO is NULL.");

        try {
            dbService.updateInstallMain(dto);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @GetMapping("/model/info")
    public ResponseEntity<String> getModelInfo(@RequestParam int index,
            @RequestParam(required = false) String modelTypeName) {
        List<ModelDTO> dtoList = new ArrayList();
        try {
            if (index == 1)
                dtoList = dbService.getModelInfoAll();
            else if (index == 2) {
                dtoList = dbService.getModelInfo(modelTypeName);
            }

        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_model_type 테이블에 데이터가 없습니다.");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return ResponseEntity.status(HttpStatus.OK).body(Util.getGson().toJson(dtoList));
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @GetMapping("/install/detail/info")
    public ResponseEntity<String> getInstallDetailInfo(@RequestParam int installMainId) {
        InstallDetailDTO installDetailDTO = new InstallDetailDTO();
        try {
            installDetailDTO = dbService.getInstallDetailInfo(installMainId);
        } catch (DbDataNotFoundException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return ResponseEntity.status(HttpStatus.OK).body(Util.getGson().toJson(installDetailDTO));
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @PutMapping("/install/detail/update")
    public ResponseEntity<String> putInstallDetailInfo(@RequestBody InstallDetailDTO dto) {
        try {
            dbService.putInstallDetailInfo(dto);
        } catch (DbDataNotFoundException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

        return ResponseEntity.status(HttpStatus.OK).body("success");
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @DeleteMapping("/device")
    public ResponseEntity<String> deleteDevice(@RequestHeader String deviceType,
            @RequestHeader Integer projectId, @RequestHeader String serialNum) {

        return ResponseEntity.ok().body("success!");
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @PutMapping("/vehicletype/update")
    public ResponseEntity<String> putVehicleTypeUpdate(@RequestParam int index, @RequestBody VehicleTypeDTO dto) {
        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DeiceUpdateDTO is NULL.");

        try {
            if (index == 1) // insert
                dbService.putVehicleTypeInsert(dto);
            else if (index == 2) // update
                dbService.putVehicleTypeUpdate(dto);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

    @PutMapping("/allupdate/main/update")
    public ResponseEntity<String> putAllUpdateMain(@RequestParam int index, @RequestBody UpdateMainDTO dto) {
        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("UpdateMainDTO is NULL.");
        try {
            if (index == 1) // insert
            {
                if (dto.getId() != 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 이 아닙니다.");
                dbService.putAllupdateMain(dto);
            } else if (index == 2) {
                if (dto.getId() == 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id is null or equl 0");
                dbService.putAllupdateMain(dto);
            } else
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("index param error");

        } catch (DbDataNotFoundException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

    @PutMapping("/allupdate/list/update")
    public ResponseEntity<String> putAllUpdateList(@RequestParam int index, @RequestBody UpdateListDTO dto) {

        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("UpdateListDTO is NULL.");

        try {
            if (index == 1) // insert
            {
                if (dto.getId() != 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 이 아닙니다.");
                dbService.putAllupdateList(dto);
            } else if (index == 2) // update
            {
                if (dto.getId() == 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id is null or equl 0");
                dbService.putAllupdateList(dto);
            } else
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("index param error");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.OK).body("seccess!");

    }

    @PutMapping("/production-main/update")
    public ResponseEntity<String> putProductionMain(@RequestParam int index, @RequestBody ProdMainDTO dto) {
        {
            if (dto == null)
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("ProdMainDTO is NULL.");

            try {
                if (index == 1) // insert
                {
                    if (dto.getId() != 0)
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 이 아닙니다.");
                    dbService.putProductionInsert(dto);
                } else if (index == 2) // update
                {
                    if (dto.getId() == 0)
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 입니다.");
                    dbService.putProductionUpdate(dto);
                }

            } catch (Exception e) {
                e.printStackTrace();
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
            }
        }
        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

    @PutMapping("/production-day/update")
    public ResponseEntity<String> putProductionDay(@RequestParam int index, @RequestBody ProdDayDTO dto) {
        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("ProdDayDTO is NULL.");

        if (dto.getProductionName() == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Production Name is NULL.");

        if (dto.getProductionDate() == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Production Date is NULL.");

        try {
            if (index == 1) // insert
            {
                if (dto.getId() != 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 이 아닙니다.");
                dbService.putProductionDayInsert(dto);
            } else if (index == 2) // update
            {
                if (dto.getId() == 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 입니다.");
                dbService.putProductionDayUpdate(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

    @PutMapping("/device-r3k/update")
    public ResponseEntity<String> putDeviceR3k(@RequestParam int index, @RequestBody DeviceR3kDTO dto) {

        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DeviceR3kDTO is NULL.");

        try {
            if (index == 1) // insert
            {
                if (dto.getId() != 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 이 아닙니다.");
                dbService.putDeviceR3kInsert(dto);

            } else if (index == 2) // update
            {
                if (dto.getId() == 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 입니다.");
                dbService.putDeviceR3kUpdate(dto);
            } else if (index == 3) // delete
            {

            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

    @PutMapping("/make-sn/update")
    public ResponseEntity<String> putMakeSn(@RequestBody MakeSnDTO dto) {
        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("MakeSnDTO is NULL.");

        if (dto.getDate() == null || dto.getModels() == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("date or models is NULL.");

        try {
            int nextCount = dbService.putMakeSn(dto);
            return ResponseEntity.status(HttpStatus.OK).body(String.valueOf(nextCount));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/test-main/update")
    public ResponseEntity<String> putTestMain(@RequestParam int index, @RequestBody TestMainDTO dto) {

        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("TestMainDTO is NULL.");

        try {
            if (index == 1) // insert
            {
                if (dto.getId() != null && dto.getId() != 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 이 아닙니다.");
                dbService.putTestMainInsert(dto);

            } else if (index == 2) // update
            {
                if (dto.getId() == null || dto.getId() == 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 입니다.");
                dbService.putTestMainUpdate(dto);
            } else if (index == 3) // delete
            {

            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

    @PutMapping("/test-itemlist/update")
    public ResponseEntity<String> putTestItemList(@RequestParam int index, @RequestBody TestItemListDTO dto) {

        if (dto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("TestItemList is NULL.");

        if (dto.getTestMainId() == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("TestMain is NULL.");

        try {

            if (index == 1) // insert
            {
                if (dto.getId() != null && dto.getId() != 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 이 아닙니다.");
                dbService.putTestItemListInsert(dto);
            } else if (index == 2) // update
            {
                if (dto.getId() == null || dto.getId() == 0)
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("id 가 NULL 입니다.");
                dbService.putTestItemListUpdate(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

        return ResponseEntity.status(HttpStatus.OK).body("seccess!");
    }

}