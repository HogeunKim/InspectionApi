package com.autoit.server.InspectionApi.service;

import java.time.LocalDate;
import java.util.List;

import com.autoit.server.InspectionApi.dto.DeviceInfo;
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
import com.autoit.server.InspectionApi.dto.test.TestItemTypeDTO;
import com.autoit.server.InspectionApi.dto.test.TestMainDTO;
import com.autoit.server.InspectionApi.dto.test.TestPosDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateCustomDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateListDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateMainDTO;
import com.autoit.server.InspectionApi.dto.update.UpdateTypeDTO;
import com.autoit.server.InspectionApi.entity.FactoryEntity;
import com.autoit.server.InspectionApi.entity.ProjectMainEntity;
import com.autoit.server.InspectionApi.exception.DbDataNotFoundException;
import com.autoit.server.InspectionApi.exception.DuplicateNameException;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
public interface DbService {
    /* factory */
    public List<FactoryEntity> getFactoryInfoAll();

    public List<FactoryEntity> getFactoryInfo(List<Integer> factroyList);

    /* project */
    public List<ProjectMainEntity> getProjectInfoAll();

    public List<ProjectMainEntity> getProjectInfo(int index, List<Integer> list);

    /* hds rack */
    public DeviceInfo getHdsRackInfo(String serialNum) throws DbDataNotFoundException;

    public List<DeviceInfo> getHdsRackInfo(List<Integer> projectList) throws DbDataNotFoundException;

    /* mod */
    public List<DeviceInfo> getModInfo(List<Integer> projectList) throws DbDataNotFoundException;

    public DeviceInfo getModInfo(String serialNum) throws DbDataNotFoundException;

    /* cam */
    public DeviceInfo getCamInfo(String serialNum) throws DbDataNotFoundException;

    public List<DeviceInfo> getCamInfo(List<Integer> list);

    public boolean putFactory(FactoryDTO dto) throws DuplicateNameException, DbDataNotFoundException;

    public boolean putProject(ProjectDTO dto) throws DuplicateNameException, DbDataNotFoundException;

    public boolean updateDeviceMain(DeviceUpdateDTO dto);

    public boolean updateInstallMain(InstallUpdateDTO dto);

    public InstallUpdateDTO getInstallMain(int deviceid);

    public List<ModelDTO> getModelInfoAll();

    public List<ModelDTO> getModelInfo(String modelTypeName) throws DbDataNotFoundException;;

    /* install detail */
    public InstallDetailDTO getInstallDetailInfo(int installMainId) throws DbDataNotFoundException;

    public boolean putInstallDetailInfo(InstallDetailDTO dto) throws DbDataNotFoundException;

    /// new

    public List<VehicleTypeDTO> getVehicleTypeInfoAll();

    public boolean putVehicleTypeInsert(VehicleTypeDTO dto) throws DuplicateNameException, DbDataNotFoundException;

    public boolean putVehicleTypeUpdate(VehicleTypeDTO dto) throws DuplicateNameException, DbDataNotFoundException;

    // update
    public List<UpdateTypeDTO> getAllupdateTypeInfoAll();

    public List<UpdateMainDTO> getAllupdateMain(String updateName) throws DbDataNotFoundException;

    public List<UpdateListDTO> getAllupdateListAll() throws DbDataNotFoundException;

    public List<UpdateListDTO> getAllupdateList(String UpdateName) throws DbDataNotFoundException;

    public List<UpdateCustomDTO> getUpdateCustomListAll() throws DbDataNotFoundException;

    public List<UpdateCustomDTO> getUpdateCustomList(Integer customNo) throws DbDataNotFoundException;

    public boolean putAllupdateMain(UpdateMainDTO dto) throws DbDataNotFoundException;

    public boolean putAllupdateList(UpdateListDTO dto) throws DbDataNotFoundException;

    // production
    public List<ProdMainDTO> getProductionAll() throws DbDataNotFoundException;

    public List<ProdMainDTO> getProductionList(String prodName, String modelName) throws DbDataNotFoundException;

    public List<ProdDayDTO> getProductionDayAll() throws DbDataNotFoundException;

    public List<ProdDayDTO> getProductionDayList(String prodName, LocalDate prodDate) throws DbDataNotFoundException;

    public boolean putProductionInsert(ProdMainDTO dto) throws DbDataNotFoundException;

    public boolean putProductionUpdate(ProdMainDTO dto) throws DbDataNotFoundException;

    public boolean putProductionDayInsert(ProdDayDTO dto) throws DbDataNotFoundException;

    public boolean putProductionDayUpdate(ProdDayDTO dto) throws DbDataNotFoundException;

    // test
    public List<DeviceR3kDTO> getDeviceR3kInfo(String hostName, String serialNo) throws DbDataNotFoundException;

    public boolean putDeviceR3kInsert(DeviceR3kDTO dto) throws DbDataNotFoundException;

    public boolean putDeviceR3kUpdate(DeviceR3kDTO dto) throws DbDataNotFoundException;

    // make sn
    public int putMakeSn(MakeSnDTO dto) throws DbDataNotFoundException;

    public List<TestPosDTO> getTestPosInfo(String testTag) throws DbDataNotFoundException;

    public List<TestItemTypeDTO> getTestItemTypeInfo(String testTag) throws DbDataNotFoundException;

    public List<TestItemListDTO> getTestItemListInfo(String hostName, boolean isActiveMain)
            throws DbDataNotFoundException;

    public boolean putTestItemListInsert(TestItemListDTO dto) throws DbDataNotFoundException;

    public boolean putTestItemListUpdate(TestItemListDTO dto) throws DbDataNotFoundException;

    // testMain
    public List<TestMainDTO> getTestMainInfo(String hostName, boolean isActiveMain) throws DbDataNotFoundException;

    public boolean putTestMainInsert(TestMainDTO dto) throws DbDataNotFoundException;

    public boolean putTestMainUpdate(TestMainDTO dto) throws DbDataNotFoundException;

    /// public boolean putDeviceR3kDelete(DeviceR3kDTO dto) throws
    /// DbDataNotFoundException;

}
