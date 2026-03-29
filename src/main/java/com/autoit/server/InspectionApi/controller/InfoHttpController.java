package com.autoit.server.InspectionApi.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.autoit.server.InspectionApi.dto.DeviceInfo;
import com.autoit.server.InspectionApi.dto.VehicleTypeDTO;
import com.autoit.server.InspectionApi.dto.prod.ProdDayDTO;
import com.autoit.server.InspectionApi.dto.prod.ProdMainDTO;
import com.autoit.server.InspectionApi.dto.test.DeviceR3kDTO;
import com.autoit.server.InspectionApi.dto.test.TestItemListDTO;
import com.autoit.server.InspectionApi.dto.test.TestItemTypeDTO;
import com.autoit.server.InspectionApi.dto.test.TestMainDTO;
import com.autoit.server.InspectionApi.dto.test.TestPosDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateListDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateMainDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateTypeDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateCustomDTO;
import com.autoit.server.InspectionApi.entity.FactoryEntity;
import com.autoit.server.InspectionApi.entity.ProjectMainEntity;
import com.autoit.server.InspectionApi.exception.DbDataNotFoundException;
import com.autoit.server.InspectionApi.service.DbService;
import com.autoit.server.InspectionApi.util.Util;

import lombok.extern.slf4j.Slf4j;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Slf4j
@RestController
public class InfoHttpController {
    @Autowired
    private DbService dbService;

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @GetMapping("/factory/info")
    public ResponseEntity<String> getFactoryInfo(@RequestParam int index,
            @RequestParam(required = false) List<Integer> factoryList) {
        List<FactoryEntity> list = null;
        if (index == 1) // all
        {
            list = dbService.getFactoryInfoAll();
        } else if (index == 2) // selected factory list
        {
            // http://localhost:8080/project/info?index=2&projectList=1&projectList=2
            list = dbService.getFactoryInfo(factoryList);

        }

        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @GetMapping("/project/info")
    public ResponseEntity<String> getProjectInfo(@RequestParam int index,
            @RequestParam(required = false) List<Integer> factoryList,
            @RequestParam(required = false) List<Integer> projectList) {
        List<ProjectMainEntity> list = null;
        try {
            switch (index) {
                case 1: // all
                {
                    list = dbService.getProjectInfoAll();
                    break;
                }
                case 2: // selected project list
                {
                    // TODO : 권한 생기면 project 가져오기.
                    // 요정 방법 :
                    // http://localhost:8080/project/info?index=2&projectList=1&projectList=2
                    list = dbService.getProjectInfo(index, projectList);
                    break;
                }
                case 3: {
                    // Factory 하위 프로젝트 조회.
                    System.out.println(factoryList.toString());
                    list = dbService.getProjectInfo(index, factoryList);
                }
            }
        }
        // catch(DbDataNotFoundException e)
        // {
        // return ResponseEntity.status(HttpStatusCode.valueOf(400)).body(null);
        // }
        catch (Exception e) {
            e.printStackTrace();
        }

        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    // index = 1 -> 일단 전체 조회 권한따라 바뀌게 구현해야됨.
    // index = 2 -> projectId별로 조회.
    @GetMapping("/device/info")
    public ResponseEntity<String> getDeviceInfo(
            @RequestParam int index, @RequestParam(required = false) List<Integer> projectList,
            @RequestParam(required = false) String serialNum) {
        DeviceInfo hdsRack = null;
        DeviceInfo mod = null;
        DeviceInfo cam = null;

        List<DeviceInfo> hdsList = null;
        List<DeviceInfo> modList = null;
        List<DeviceInfo> camList = null;

        try {
            if (index == 1) // HDS 조회
            {

                if ((projectList == null || projectList.size() == 0) && (serialNum.equals("") || serialNum == null))
                    if ((projectList == null || projectList.size() == 0)
                            && (serialNum.equals("") || serialNum == null)) {
                        return ResponseEntity.status(HttpStatusCode.valueOf(400))
                                .body("Req to One Param.(projectList (or) SerialNum)");
                    }

                if (projectList != null && projectList.size() > 0) // projectList로 조회
                {
                    hdsList = dbService.getHdsRackInfo(projectList);
                    return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(hdsList));
                } else // SerialNum 조회
                {
                    hdsRack = dbService.getHdsRackInfo(serialNum);
                    if (hdsRack == null) {
                        return ResponseEntity.status(HttpStatusCode.valueOf(400))
                                .body("tbl_device_main 테이블에 데이터가 없습니다.");
                    }

                    return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(hdsRack));
                }
            } else if (index == 2) // MOD 조회
            {
                if ((projectList == null || projectList.size() == 0) && (serialNum.equals("") || serialNum == null)) {
                    return ResponseEntity.status(HttpStatusCode.valueOf(400))
                            .body("Req to One Param.(projectList (or) SerialNum)");
                }

                if (projectList != null && projectList.size() > 0) // projectList로 조회
                {
                    modList = dbService.getModInfo(projectList);
                    return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(modList));
                } else // cpuId로 조회
                {
                    mod = dbService.getModInfo(serialNum);
                    if (mod == null) {
                        return ResponseEntity.status(HttpStatusCode.valueOf(400))
                                .body("tbl_device_main 테이블에 데이터가 없습니다.");
                    }
                    return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(mod));
                }
            } else if (index == 3) // 악세서리 조회(CAM 등)
            {
                if ((projectList == null || projectList.size() == 0) && (serialNum.equals("") || serialNum == null)) {
                    return ResponseEntity.status(HttpStatusCode.valueOf(400))
                            .body("Req to One Param.(projectList (or) SerialNum)");
                }

                if (projectList != null && projectList.size() > 0) // projectList로 조회
                {
                    camList = dbService.getCamInfo(projectList);
                    return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(camList));
                } else // cpuId로 조회
                {
                    cam = dbService.getCamInfo(serialNum);
                    return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(cam));
                }

            }
        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_device_main 테이블에 데이터가 없습니다.");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return ResponseEntity.status(HttpStatusCode.valueOf(500)).body(null);
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @GetMapping("/vehicletype/info")
    public ResponseEntity<String> getVehicleTypeInfo() {
        List<VehicleTypeDTO> list = null;
        list = dbService.getVehicleTypeInfoAll();
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }
    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//

    @GetMapping("/allupdate/type/info")
    public ResponseEntity<String> getAllupdateTypeInfo() {
        List<UpdateTypeDTO> list = null;
        list = dbService.getAllupdateTypeInfoAll();
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    @GetMapping("/allupdate/main/info")
    public ResponseEntity<String> getAllupdateMainInfo(
            @RequestParam(required = false) String updateName) {
        List<UpdateMainDTO> list = null;

        try {
            list = dbService.getAllupdateMain(updateName);

        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_device_main 테이블에 데이터가 없습니다.");
        }
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    @GetMapping("/allupdate/list/info")
    public ResponseEntity<String> getAllupdateList(@RequestParam(required = false) String updateName) {

        List<UpdateListDTO> list = null;
        try {

            if (updateName == null || updateName.equals(""))
                list = dbService.getAllupdateListAll();
            else
                list = dbService.getAllupdateList(updateName);

            // if (index == 1)
            // list = dbService.getAllupdateListAll();
            // else if (index == 2) {
            // if (updateName == null || updateName.equals(""))
            // return ResponseEntity.status(HttpStatusCode.valueOf(400))
            // .body("Invalid updateName");
            // list = dbService.getAllupdateList(updateName);
            // } else
            // return ResponseEntity.status(HttpStatusCode.valueOf(400))
            // .body("Invalid index");

        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_device_main 테이블에 데이터가 없습니다.");
        }
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    @GetMapping("/allupdate/custom/info")
    public ResponseEntity<String> getUpdateCustomList(@RequestParam(required = false) Integer customNo  ) {
        List<UpdateCustomDTO> list = null;
        try {
            if (customNo == null)
                list = dbService.getUpdateCustomListAll();
            else
                list = dbService.getUpdateCustomList(customNo);
        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_update_custom 테이블에 데이터가 없습니다.");
        }
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    @GetMapping("/production-main/info")
    public ResponseEntity<String> getProductionInfo(@RequestParam int index,
            @RequestParam(required = false) String prodName,
            @RequestParam(required = false) String modelName) {
        List<ProdMainDTO> list = null;
        try {
            if (index == 1) // all read
            {
                list = dbService.getProductionAll();
            } else if (index == 2) // select read
            {
                if (prodName == null && modelName == null)
                    return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("All parameters are null");
                list = dbService.getProductionList(prodName, modelName);
            }

        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_prod_main 테이블에 데이터가 없습니다.");
        }
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    @GetMapping("/production-day/info")
    public ResponseEntity<String> getProductionDayInfo(@RequestParam int index,
            @RequestParam(required = false) String prodName,
            @RequestParam(required = false) LocalDate prodDayDate) {
        List<ProdDayDTO> list = null;
        try {
            if (index == 1) // all read
            {
                list = dbService.getProductionDayAll();
            } else if (index == 2) // select read
            {
                if (prodName == null && prodDayDate == null)
                    return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("Allparameters are null");
                list = dbService.getProductionDayList(prodName, prodDayDate);
            }

        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_prod_main 테이블에 데이터가 없습니다.");
        }

        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));

    }

    @GetMapping("/device-r3k/info")
    // public ResponseEntity<String> getR3kDeviceInfo(@RequestParam int index,
    public ResponseEntity<String> getR3kDeviceInfo(
            @RequestParam(required = false) String hostName,
            @RequestParam(required = false) String serialNo) {

        List<DeviceR3kDTO> list = null;

        try {
            list = dbService.getDeviceR3kInfo(hostName, serialNo);
        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_r3k_main 테이블에 데이터가 없습니다.");
        }

        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    @GetMapping("/test-pos/info")
    public ResponseEntity<String> getTestPosInfo(@RequestParam(required = false) String testTag) {
        List<TestPosDTO> list = null;
        try {
            list = dbService.getTestPosInfo(testTag);
        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_test_pos 테이블에 데이터가 없습니다.");
        }
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    @GetMapping("/test-itemtype/info")
    public ResponseEntity<String> getTestItemTypeInfo(@RequestParam(required = false) String testTag) {

        List<TestItemTypeDTO> list = null;
        try {
            list = dbService.getTestItemTypeInfo(testTag);
        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_test_pos 테이블에 데이터가 없습니다.");
        }
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));

    }

    @GetMapping("/test-itemlist/info")
    public ResponseEntity<String> getTestItemListInfo(@RequestParam(required = false) boolean isActiveDevice,
            @RequestParam(required = false) String hostName) {
        List<TestItemListDTO> list = null;

        try {
            list = dbService.getTestItemListInfo(hostName, isActiveDevice);
        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_test_main 테이블에 데이터가 없습니다.");
        }

        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    @GetMapping("/test-main/info")
    public ResponseEntity<String> getTestMainInfo(@RequestParam(required = false) boolean isActiveDevice,
            @RequestParam(required = false) String hostName) {
        List<TestMainDTO> list = null;
        try {
            list = dbService.getTestMainInfo(hostName, isActiveDevice);
        } catch (DbDataNotFoundException e) {
            return ResponseEntity.status(HttpStatusCode.valueOf(400)).body("tbl_test_main 테이블에 데이터가 없습니다.");
        }

        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    }

    // @GetMapping("/test-itemlist/info")
    // public ResponseEntity<String> getTestItemListInfo(@RequestParam(required =
    // false) String testTag) {
    // {
    // List<TestItemListDTO> list = null;

    // return
    // ResponseEntity.status(HttpStatusCode.valueOf(200)).body(Util.getGson().toJson(list));
    // }

}
