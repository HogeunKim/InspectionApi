package com.autoit.server.InspectionApi.service;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
import com.autoit.server.InspectionApi.entity.DeviceMainEntity;
import com.autoit.server.InspectionApi.entity.FactoryEntity;
import com.autoit.server.InspectionApi.entity.InstallDetailEntity;
import com.autoit.server.InspectionApi.entity.InstallMainEntity;
import com.autoit.server.InspectionApi.entity.MakeSnEntity;
import com.autoit.server.InspectionApi.entity.ModelEntity;
import com.autoit.server.InspectionApi.entity.ModelTypeEntity;
import com.autoit.server.InspectionApi.entity.ProjectMainEntity;
import com.autoit.server.InspectionApi.entity.VehicleTypeEntity;
import com.autoit.server.InspectionApi.entity.prod.ProdDayEntity;
import com.autoit.server.InspectionApi.entity.prod.ProdMainEntity;
import com.autoit.server.InspectionApi.entity.test.DeviceR3kEntity;
import com.autoit.server.InspectionApi.entity.test.TestItemListEntity;
import com.autoit.server.InspectionApi.entity.test.TestItemTypeEntity;
import com.autoit.server.InspectionApi.entity.test.TestMainEntity;
import com.autoit.server.InspectionApi.entity.test.TestPosEntity;
import com.autoit.server.InspectionApi.entity.test.TestTagEntity;
import com.autoit.server.InspectionApi.entity.update.UpdateCustomEntity;
import com.autoit.server.InspectionApi.entity.update.UpdateListEntity;
import com.autoit.server.InspectionApi.entity.update.UpdateMainEntity;
import com.autoit.server.InspectionApi.entity.update.UpdateTypeEntity;
import com.autoit.server.InspectionApi.exception.DbDataNotFoundException;
import com.autoit.server.InspectionApi.exception.DuplicateNameException;
import com.autoit.server.InspectionApi.repository.RepoDeviceMain;
import com.autoit.server.InspectionApi.repository.RepoDeviceStatus;
import com.autoit.server.InspectionApi.repository.RepoFactory;
import com.autoit.server.InspectionApi.repository.RepoFw;
import com.autoit.server.InspectionApi.repository.RepoInstallDetail;
import com.autoit.server.InspectionApi.repository.RepoInstallMain;
import com.autoit.server.InspectionApi.repository.RepoMakeSn;
import com.autoit.server.InspectionApi.repository.RepoModel;
import com.autoit.server.InspectionApi.repository.RepoModelType;
import com.autoit.server.InspectionApi.repository.RepoProjectMain;
import com.autoit.server.InspectionApi.repository.RepoRefImage;
import com.autoit.server.InspectionApi.repository.RepoSnapshot;
import com.autoit.server.InspectionApi.repository.RepoVehicleType;
import com.autoit.server.InspectionApi.repository.prod.RepoProdDay;
import com.autoit.server.InspectionApi.repository.prod.RepoProdMain;
import com.autoit.server.InspectionApi.repository.test.RepoDeviceR3K;
import com.autoit.server.InspectionApi.repository.test.RepoTestItemList;
import com.autoit.server.InspectionApi.repository.test.RepoTestItemType;
import com.autoit.server.InspectionApi.repository.test.RepoTestMain;
import com.autoit.server.InspectionApi.repository.test.RepoTestPos;
import com.autoit.server.InspectionApi.repository.test.RepoTestTag;
import com.autoit.server.InspectionApi.repository.update.RepoUpdateCustom;
import com.autoit.server.InspectionApi.repository.update.RepoUpdateList;
import com.autoit.server.InspectionApi.repository.update.RepoUpdateMain;
import com.autoit.server.InspectionApi.repository.update.RepoUpdateType;
import com.autoit.server.InspectionApi.util.Util;

import lombok.extern.slf4j.Slf4j;

//------------------------------------------------------------------------------------------------//
//
//------------------------------------------------------------------------------------------------//
@Slf4j
@Service
public class DbServiceImpl implements DbService {
    @Autowired
    RepoDeviceMain repoDeviceMain;

    @Autowired
    RepoDeviceStatus repoDeviceStatus;

    @Autowired
    RepoModel repoModel;

    @Autowired
    RepoModelType repoModelType;

    @Autowired
    RepoInstallMain repoInstallMain;

    @Autowired
    RepoRefImage repoRefImage;

    @Autowired
    RepoSnapshot repoSnapshot;

    @Autowired
    RepoFw repoFw;

    @Autowired
    RepoFactory repoFactory;

    @Autowired
    RepoProjectMain repoProjectMain;

    @Autowired
    RepoInstallDetail repoInstallDetail;

    // new
    @Autowired
    RepoVehicleType repoVehicleType;

    @Autowired
    RepoUpdateType repoUpdateType;

    @Autowired
    RepoUpdateMain repoUpdateMain;

    @Autowired
    RepoUpdateList repoUpdateList;

    @Autowired
    RepoUpdateCustom repoUpdateCustom;

    @Autowired
    RepoMakeSn repoMakeSn;

    @Autowired
    RepoProdMain repoProdMain;

    @Autowired
    RepoProdDay repoProdDay;

    @Autowired
    RepoDeviceR3K repoDeviceR3k;

    @Autowired
    RepoTestTag repoTestTag;

    @Autowired
    RepoTestPos repoTestPos;

    @Autowired
    RepoTestMain repoTestMain;

    @Autowired
    RepoTestItemType repoTestItemType;

    @Autowired
    RepoTestItemList repoTestItemList;

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public List<FactoryEntity> getFactoryInfoAll() {
        List<FactoryEntity> list = null;
        list = repoFactory.findAll();

        System.out.println(list.toString());

        return list;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public List<FactoryEntity> getFactoryInfo(List<Integer> factroyList) {
        List<FactoryEntity> list = null;
        list = repoFactory.findByIdIn(factroyList);

        System.out.println(list.toString());

        return list;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public List<ProjectMainEntity> getProjectInfoAll() {
        List<ProjectMainEntity> list = null;
        list = repoProjectMain.findAll();

        return list;
    }

    private boolean checkModelType(String type, int modelId) throws DbDataNotFoundException {
        ModelTypeEntity entity = repoModelType.findByType(type);
        if (entity == null)
            throw new DbDataNotFoundException("ModelTypeEntity Not Found Exception");

        if (entity.getType().equals("HDS_RACK")
                || entity.getType().equals("HDS_MOD")
                || entity.getType().equals("HDS_CAM")) {
            ModelEntity modelEntity = repoModel.findById(modelId).get();
            if (modelEntity == null)
                throw new DbDataNotFoundException("ModelEntity Not Found Exception");

            if (modelEntity.getModelTypeId().getId() != entity.getId())
                throw new DbDataNotFoundException("ModelTypeEntity Not Found Exception");
        } else {
            throw new DbDataNotFoundException("HDS_RACK, HDS_MOD, HDS_CAM different Exception");
        }

        return true;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public DeviceInfo getHdsRackInfo(String serialNum) throws DbDataNotFoundException {
        // DeviceMain 조회.
        DeviceMainEntity entity = repoDeviceMain.findBySerialNumber(serialNum).get();
        if (entity == null)
            throw new DbDataNotFoundException("DeviceMainEntity Not Found Exception");

        DeviceInfo deviceInfo = new DeviceInfo();
        try {
            if (checkModelType("HDS_RACK", entity.getModelId().getId())) {
                deviceInfo.setHdsRackId(entity.getId());
                deviceInfo.setHdsRackSerialNum(entity.getSerialNumber());
                deviceInfo.setHdsTitle(entity.getTitleName());
            }
        } catch (DbDataNotFoundException e) {
            throw new DbDataNotFoundException("HDS_RACK, HDS_MOD, HDS_CAM different Exception");
        }

        return deviceInfo;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public List<DeviceInfo> getHdsRackInfo(List<Integer> projectList) throws DbDataNotFoundException {
        List<DeviceInfo> listDeviceInfo = new ArrayList<>();

        List<ProjectMainEntity> findProjectList;
        List<InstallMainEntity> findInstallListRack;

        if (projectList == null) {
            findProjectList = repoProjectMain.findAll();
        } else {
            findProjectList = repoProjectMain.findByIdIn(projectList);
        }

        findInstallListRack = repoInstallMain.findByProjectIdInAndDeviceLevel(findProjectList, 1); // Rack 조회

        findInstallListRack.forEach(hds -> {
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.setFactoryId(hds.getProjectId().getFactoryId().getId());
            deviceInfo.setFactoryName(hds.getProjectId().getFactoryId().getName());
            deviceInfo.setHdsRackId(hds.getDeviceId().getId());
            deviceInfo.setHdsRackSerialNum(hds.getDeviceId().getSerialNumber());

            listDeviceInfo.add(deviceInfo);
        });

        return listDeviceInfo;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public List<DeviceInfo> getModInfo(List<Integer> projectList) throws DbDataNotFoundException {
        List<DeviceInfo> listDeviceInfo = new ArrayList<>(); // 초기화

        List<ProjectMainEntity> findProjectList;
        List<InstallMainEntity> findInstallListRack;
        List<InstallMainEntity> findInstallListSet;

        if (projectList == null) {
            findProjectList = repoProjectMain.findAll();
        } else {
            findProjectList = repoProjectMain.findByIdIn(projectList);
        }

        findInstallListRack = repoInstallMain.findByProjectIdInAndDeviceLevel(findProjectList, 1); // Rack 조회
        findInstallListSet = repoInstallMain.findByProjectIdInAndDeviceLevel(findProjectList, 2); // mod 조회

        findInstallListRack.forEach(hds -> {
            findInstallListSet.stream()
                    .filter(mod -> mod.getDeviceUpperId() == hds.getDeviceId().getId())
                    .forEach(mod -> {
                        DeviceInfo deviceInfo = new DeviceInfo();
                        deviceInfo.setFactoryId(mod.getProjectId().getFactoryId().getId());
                        deviceInfo.setFactoryName(mod.getProjectId().getFactoryId().getName());
                        deviceInfo.setHdsRackId(hds.getDeviceId().getId());
                        deviceInfo.setHdsRackSerialNum(hds.getDeviceId().getSerialNumber());
                        deviceInfo.setModId(mod.getDeviceId().getId());
                        deviceInfo.setModSerialNum(mod.getDeviceId().getSerialNumber());
                        deviceInfo.setModTitle(mod.getDeviceId().getTitleName());
                        deviceInfo.setCpuId(mod.getDeviceId().getCpuId());
                        deviceInfo.setPcbId(mod.getDeviceId().getPcbId());

                        listDeviceInfo.add(deviceInfo);
                    });
        });

        if (listDeviceInfo.isEmpty()) {
            throw new DbDataNotFoundException("No device information found.");
        }

        return listDeviceInfo;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public DeviceInfo getModInfo(String serialNum) throws DbDataNotFoundException {
        // DeviceMain 조회.
        DeviceInfo deviceInfo = new DeviceInfo();

        DeviceMainEntity entity = repoDeviceMain.findBySerialNumber(serialNum).get();
        if (entity == null)
            throw new DbDataNotFoundException("Device Not Found Exception - tbl_device_main");

        try {
            if (checkModelType("HDS_MOD", entity.getModelId().getId())) {
                deviceInfo.setModId(entity.getId());
                deviceInfo.setModSerialNum(entity.getSerialNumber());
                deviceInfo.setCpuId(entity.getCpuId());
                deviceInfo.setPcbId(entity.getPcbId());
            }
        } catch (DbDataNotFoundException e) {
            throw new DbDataNotFoundException("HDS_RACK, HDS_MOD, HDS_CAM different Exception");
        }

        return deviceInfo;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public DeviceInfo getCamInfo(String serialNum) throws DbDataNotFoundException {
        // DeviceMain 조회.
        DeviceInfo deviceInfo = new DeviceInfo();

        DeviceMainEntity entity = repoDeviceMain.findBySerialNumber(serialNum).get();
        if (entity == null)
            throw new DbDataNotFoundException("Device Not Found Exception - tbl_device_main");

        try {
            if (checkModelType("HDS_CAM", entity.getModelId().getId())) {
                deviceInfo.setCamId(entity.getId());
                deviceInfo.setCamSerialNum(entity.getSerialNumber());
            }
        } catch (DbDataNotFoundException e) {
            throw new DbDataNotFoundException("HDS_RACK, HDS_MOD, HDS_CAM different Exception");
        }

        return deviceInfo;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public List<ProjectMainEntity> getProjectInfo(int index, List<Integer> list) {
        List<ProjectMainEntity> resultList = null;

        if (index == 2) {
            // System.out.println(list.toString());
            resultList = repoProjectMain.findByIdIn(list);
        } else if (index == 3) {
            List<FactoryEntity> factoryList = getFactoryInfo(list);
            resultList = repoProjectMain.findByFactoryIdIn(factoryList);
        }

        System.out.println(resultList.toString());

        return resultList;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public List<DeviceInfo> getCamInfo(List<Integer> projectList) {
        List<ProjectMainEntity> findProjectList = repoProjectMain.findByIdIn(projectList);
        List<InstallMainEntity> findInstallList1 = repoInstallMain.findByProjectIdInAndDeviceLevel(findProjectList, 1); // Rack
                                                                                                                        // 조회
        List<InstallMainEntity> findInstallList2 = repoInstallMain.findByProjectIdInAndDeviceLevel(findProjectList, 2); // mod
                                                                                                                        // 조회
        List<InstallMainEntity> findInstallList3 = repoInstallMain.findByProjectIdInAndDeviceLevel(findProjectList, 3); // Cam
                                                                                                                        // 조회
        List<InstallDetailEntity> findInstallDetailList = repoInstallDetail.findByInstallMainIdIn(findInstallList3);

        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!");
        System.out.println(findInstallDetailList.toString());
        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!");

        List<DeviceInfo> list = new ArrayList();

        for (InstallMainEntity rack : findInstallList1) {
            findInstallList2.stream()
                    .filter(mod -> mod.getDeviceUpperId().equals(rack.getDeviceId().getId()))
                    .forEach(mod -> {

                        findInstallList3.stream()
                                .filter(cam -> cam.getDeviceUpperId().equals(mod.getDeviceId().getId()))
                                .forEach(cam -> {
                                    // System.out.println(cam);
                                    findInstallDetailList.stream()
                                            .filter(camDetail -> camDetail.getInstallMainId().getId() == cam.getId())
                                            .forEach(camDetail -> {
                                                System.out.println(camDetail);
                                                DeviceInfo info = new DeviceInfo();
                                                info.setFactoryId(mod.getProjectId().getFactoryId().getId());
                                                info.setFactoryName(mod.getProjectId().getFactoryId().getName());

                                                info.setProjectId(mod.getProjectId().getId());
                                                info.setProjectName(mod.getProjectId().getName());

                                                info.setHdsRackId(rack.getDeviceId().getId());
                                                info.setHdsRackSerialNum(rack.getDeviceId().getSerialNumber());

                                                // genes007
                                                // info.setModId(rack.getDeviceId().getId());
                                                // info.setModSerialNum(rack.getDeviceId().getSerialNumber());
                                                info.setModId(mod.getDeviceId().getId());
                                                info.setModSerialNum(mod.getDeviceId().getSerialNumber());

                                                info.setCamId(cam.getDeviceId().getId());
                                                info.setCamSerialNum(cam.getDeviceId().getSerialNumber());
                                                info.setCamNum(camDetail.getCamNum());

                                                // 250908
                                                info.setLineNum(camDetail.getLineNum());

                                                info.setAxisX(mod.getX());
                                                info.setAxisY(mod.getY());
                                                info.setStatus(mod.getStatus());

                                                list.add(info);
                                            });
                                });
                    });
        }

        return list;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public boolean putFactory(FactoryDTO dto) throws DuplicateNameException, DbDataNotFoundException {

        // genes007
        // FactoryEntity checkEntity = repoFactory.findByName(dto.getName());
        // if (checkEntity != null) {
        // throw new DuplicateNameException("DuplicateName Exception");
        // }

        FactoryEntity saveEntity = null;
        if (dto.getIndex() == 1) // index : 1 -> Insert
        {
            saveEntity = FactoryEntity.builder()
                    .name(dto.getName())
                    .managerName(dto.getManagerName())
                    .managerPhone(dto.getManagerPhone())
                    .address(dto.getAddress())
                    .isDelete(false)
                    .build();
        } else if (dto.getIndex() == 2) // idex : 2 -> update
        {
            if (dto.getId() == null)
                throw new DbDataNotFoundException("projectId is Null Point Exception");

            saveEntity = FactoryEntity.builder()
                    .id(dto.getId())
                    .name(dto.getName())
                    .managerName(dto.getManagerName())
                    .managerPhone(dto.getManagerPhone())
                    .address(dto.getAddress())
                    .isDelete(false)
                    .build();
        }

        repoFactory.save(saveEntity);

        return true;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public boolean putProject(ProjectDTO dto) throws DuplicateNameException, DbDataNotFoundException {
        FactoryEntity checkFactory = repoFactory.findById(dto.getFactoryId())
                .orElseThrow(() -> new DbDataNotFoundException("Factory Not Found Exception"));

        List<ProjectMainEntity> listProject = repoProjectMain.findByFactoryId(checkFactory);

        // factory와 맵핑된 project 데이터 중 ProjectDTO의 name과 중복 검사.
        // if (listProject != null) {
        // if (listProject.stream()
        // .filter(projectEntity ->
        // projectEntity.getName().equals(dto.getName())).toList().size() != 0) {
        // throw new DuplicateNameException("Project Name DuplicateName Exception");
        // }
        // }

        ProjectMainEntity saveEntity = null;
        if (dto.getIndex() == 1) // index : 1 -> insert
        {

            saveEntity = ProjectMainEntity.builder()
                    .name(dto.getName())
                    .note(dto.getNote())
                    .factoryId(checkFactory)
                    .isDelete(false)
                    .vehicle(dto.getVehicle())
                    .build();
        } else if (dto.getIndex() == 2) // index : 2 -> update.
        {
            if (dto.getId() == null)
                throw new DbDataNotFoundException("projectId is Null Point Exception");

            saveEntity = ProjectMainEntity.builder()
                    .id(dto.getId())
                    .name(dto.getName())
                    .note(dto.getNote())
                    .factoryId(checkFactory)
                    .isDelete(false)
                    .vehicle(dto.getVehicle())
                    .build();
        }

        repoProjectMain.save(saveEntity);

        return true;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public boolean updateDeviceMain(DeviceUpdateDTO dto) {
        if (dto.getIndex() == 1) // Insert
        {
            ModelEntity modelEntity = repoModel.findById(dto.getModelId()).get();

            DeviceMainEntity entity = DeviceMainEntity.builder()
                    .hostName(dto.getHostName())
                    .cpuId(dto.getCpuId())
                    .pcbId(dto.getPcbId())
                    .serialNumber(dto.getSerialNumber())
                    .vehicleName(dto.getVehicleName())
                    .setId(dto.getSetId())
                    .titleName(dto.getTitleName())
                    .modelId(modelEntity)
                    .isDelete(false)
                    .build();
            repoDeviceMain.save(entity);
        } else // Update.
        {
            ModelEntity modelEntity = repoModel.findById(dto.getModelId()).get();

            DeviceMainEntity entity = DeviceMainEntity.builder()
                    .id(dto.getId())
                    .hostName(dto.getHostName())
                    .cpuId(dto.getCpuId())
                    .pcbId(dto.getPcbId())
                    .serialNumber(dto.getSerialNumber())
                    .vehicleName(dto.getVehicleName())
                    .setId(dto.getSetId())
                    .titleName(dto.getTitleName())
                    .modelId(modelEntity)
                    .build();
            repoDeviceMain.save(entity);
        }

        return true;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public boolean updateInstallMain(InstallUpdateDTO dto) {
        ProjectMainEntity projectMainentity = repoProjectMain.findById(dto.getProjectId()).get();
        DeviceMainEntity deviceMainEntity = repoDeviceMain.findById(dto.getDeviceId()).get();

        if (projectMainentity == null || deviceMainEntity == null)
            return false;

        if (dto.getIndex() == 1) // Insert.
        {
            InstallMainEntity entity = InstallMainEntity.builder()
                    .deviceUpperId(dto.getDeviceUpperId())
                    .scaleX(dto.getScaleX())
                    .scaleY(dto.getScaleY())
                    .status(dto.getStatus())
                    .insertDatetime(Timestamp.valueOf(LocalDateTime.now()))
                    .updateDatetime(null)
                    .deviceLevel(dto.getDeviceLevel())
                    .projectId(projectMainentity)
                    .deviceId(deviceMainEntity)
                    .isDelete(false)
                    .build();
            repoInstallMain.save(entity);
        } else // update(index == 2).
        {
            InstallMainEntity entity = InstallMainEntity.builder()
                    .id(dto.getId())
                    .deviceUpperId(dto.getDeviceUpperId())
                    .scaleX(dto.getScaleX())
                    .scaleY(dto.getScaleY())
                    .status(dto.getStatus())
                    .insertDatetime(dto.getInsertDatetime())
                    .updateDatetime(Timestamp.valueOf(LocalDateTime.now()))
                    .deviceLevel(dto.getDeviceLevel())
                    .projectId(projectMainentity)
                    .deviceId(deviceMainEntity)
                    .isDelete(false)
                    .build();
            repoInstallMain.save(entity);
        }

        return true;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public InstallUpdateDTO getInstallMain(int deviceId) {
        DeviceMainEntity deviceMainEntity = repoDeviceMain.findById(deviceId).get();
        InstallMainEntity installMainEntity = repoInstallMain.findByDeviceId(deviceMainEntity);

        InstallUpdateDTO dto = new InstallUpdateDTO();
        dto.setIndex(null);
        dto.setId(installMainEntity.getId());
        dto.setDeviceUpperId(installMainEntity.getDeviceUpperId());
        dto.setScaleX(installMainEntity.getScaleX());
        dto.setScaleY(installMainEntity.getScaleY());
        dto.setStatus(installMainEntity.getStatus());
        dto.setInsertDatetime(installMainEntity.getInsertDatetime());
        dto.setUpdateDatetime(installMainEntity.getUpdateDatetime());
        dto.setDeviceLevel(installMainEntity.getDeviceLevel());
        dto.setProjectId(installMainEntity.getProjectId().getId());
        dto.setDeviceId(installMainEntity.getDeviceId().getId());
        dto.setIsDelete(installMainEntity.getIsDelete());

        return dto;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public List<ModelDTO> getModelInfoAll() {
        List<ModelDTO> listDto = new ArrayList<>();
        List<ModelEntity> entityList = repoModel.findAll();

        entityList.stream()
                .forEach(item -> {
                    ModelDTO dto = new ModelDTO();
                    dto.setId(item.getId());
                    // dto.setName(item.getName());
                    dto.setModelName(item.getName());
                    dto.setModelTag(item.getModel_tag());
                    dto.setModelTypeName(item.getModelTypeId().getType());
                    listDto.add(dto);
                });

        return listDto;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public List<ModelDTO> getModelInfo(String modelTypeName) throws DbDataNotFoundException {
        List<ModelDTO> listDto = new ArrayList<>(); // 초기화

        ModelTypeEntity entity = repoModelType.findByType(modelTypeName);
        if (entity == null)
            throw new DbDataNotFoundException("modelType Not Found Exception");

        List<ModelEntity> entityList = repoModel.findAllByModelTypeId(entity);
        if (entityList == null)
            throw new DbDataNotFoundException("modelType Not Found Exception");

        entityList.stream()
                .forEach(item -> {
                    ModelDTO dto = new ModelDTO();
                    dto.setId(item.getId());
                    // dto.setName(item.getName());
                    dto.setModelName(item.getName());
                    dto.setModelTag(item.getModel_tag());
                    dto.setModelTypeName(item.getModelTypeId().getType());
                    listDto.add(dto);
                });

        return listDto;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public InstallDetailDTO getInstallDetailInfo(int installMainId) throws DbDataNotFoundException {

        InstallMainEntity installMainEntity = repoInstallMain.findById(installMainId).get();
        if (installMainEntity == null)
            throw new DbDataNotFoundException("InstallMainEntity Not Found Exception");

        InstallDetailEntity installDetailEntity = repoInstallDetail.findByInstallMainId(installMainEntity);
        if (installDetailEntity == null)
            throw new DbDataNotFoundException("InstallDetailEntity Not Found Exception");

        InstallDetailDTO dto = new InstallDetailDTO();
        dto.setId(installDetailEntity.getId());
        dto.setCamNum(installDetailEntity.getCamNum());
        dto.setLineNum(installDetailEntity.getLineNum());
        dto.setInstallMainId(installMainEntity.getId());

        return dto;
    }

    // --------------------------------------------------------------------------------------------//
    //
    // --------------------------------------------------------------------------------------------//
    @Override
    public boolean putInstallDetailInfo(InstallDetailDTO dto) throws DbDataNotFoundException {
        InstallMainEntity installMainEntity = repoInstallMain.findById(dto.getInstallMainId()).get();
        InstallDetailEntity installDetailEntity = repoInstallDetail.findByInstallMainId(installMainEntity);

        if (installDetailEntity == null)
            throw new DbDataNotFoundException("InstallDetailEntity Not Found Exception");

        try {
            InstallDetailEntity saveEntity = InstallDetailEntity.builder()
                    .id(dto.getId())
                    .camNum(dto.getCamNum())
                    .lineNum(dto.getLineNum())
                    .installMainId(installMainEntity)
                    .build();
            repoInstallDetail.save(saveEntity);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

        return true;
    }

    public void deleteDevice(int projectId, String serialNum) throws DbDataNotFoundException {
        ProjectMainEntity projEntity = repoProjectMain.findById(projectId).get();
        DeviceMainEntity deviceEntity = repoDeviceMain.findBySerialNumber(serialNum).get();
        Optional<InstallMainEntity> installMainEntity = repoInstallMain.findByProjectIdAndDeviceId(projEntity,
                deviceEntity);

        if (installMainEntity.isPresent() == false)
            throw new DbDataNotFoundException("Not Found ProjectId (OR) SerialNumber");

        // device transaction

        // device

    }

    private void deleteHdsRack() {

    }

    private void deleteMod() {

    }

    private void deleteCam() {

    }

    public boolean isProjectAndSerialNum(Optional<InstallMainEntity> installMainEntity) {
        if (installMainEntity.isPresent())
            return true;
        return false;
    }

    /// new

    @Override
    public List<VehicleTypeDTO> getVehicleTypeInfoAll() {
        List<VehicleTypeDTO> listDto = new ArrayList<>();

        List<VehicleTypeEntity> list = null;
        list = repoVehicleType.findAll();

        // System.out.println(list.toString());

        list.stream()
                .forEach(item -> {
                    VehicleTypeDTO dto = new VehicleTypeDTO();
                    dto.setId(item.getId());
                    dto.setTypeName(item.getName());
                    dto.setTypeTag(item.getTag());
                    // dto.setName(item.getName());
                    listDto.add(dto);
                });

        return listDto;
    }

    @Override
    public boolean putVehicleTypeInsert(VehicleTypeDTO dto) throws DuplicateNameException, DbDataNotFoundException {
        if (dto.getId() > 0)
            throw new DbDataNotFoundException("VehicleTypeId is Not Null Point Exception");

        VehicleTypeEntity entrEntity2 = repoVehicleType.findByName(dto.getTypeName());
        if (entrEntity2 != null)
            throw new DuplicateNameException("Duplicate vehicleType name Exception");

        VehicleTypeEntity entrEntity = repoVehicleType.findByTag(dto.getTypeTag());
        if (entrEntity != null)
            throw new DuplicateNameException("Duplicate vehicleType tag Exception");

        try {
            VehicleTypeEntity saveEntity = VehicleTypeEntity.builder()
                    .name(dto.getTypeName())
                    .tag(dto.getTypeTag())
                    .build();
            repoVehicleType.save(saveEntity);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    @Override
    public boolean putVehicleTypeUpdate(VehicleTypeDTO dto) throws DuplicateNameException, DbDataNotFoundException {
        if (dto.getId() == 0)
            throw new DbDataNotFoundException("VehicleTypeId is 0");

        VehicleTypeEntity checkId = repoVehicleType.findById(dto.getId())
                .orElseThrow(() -> new DbDataNotFoundException("VehicleTypeId Not Found Exception"));

        // Tag Check Not Used

        VehicleTypeEntity entrEntity2 = repoVehicleType.findByName(dto.getTypeName());
        if (entrEntity2 != null)
            throw new DuplicateNameException("Duplicate vehicleType name Exception");

        try {
            VehicleTypeEntity saveEntity = VehicleTypeEntity.builder()
                    .id(dto.getId())
                    .name(dto.getTypeName())
                    .tag(dto.getTypeTag())
                    .build();
            repoVehicleType.save(saveEntity);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /// update
    @Override
    public List<UpdateTypeDTO> getAllupdateTypeInfoAll() {
        List<UpdateTypeDTO> listDto = new ArrayList<>();

        List<UpdateTypeEntity> list = null;
        list = repoUpdateType.findAll();

        // System.out.println(list.toString());

        list.stream()
                .forEach(item -> {
                    UpdateTypeDTO dto = new UpdateTypeDTO();
                    dto.setId(item.getId());
                    dto.setTypeName(item.getName());
                    dto.setTypeTag(item.getTag());
                    dto.setDesc(item.getDescription());
                    // dto.setName(item.getName());
                    listDto.add(dto);
                });
        return listDto;
    }

    @Override
    public List<UpdateMainDTO> getAllupdateMain(String updateName) throws DbDataNotFoundException {
        List<UpdateMainDTO> listDto = new ArrayList<>();
        List<UpdateMainEntity> entities = null;
        if (updateName == null || updateName.equals("")) {
            entities = repoUpdateMain.findAll();
        } else {
            UpdateMainEntity entity = repoUpdateMain.findByName(updateName);
            if (entity != null) {
                entities = new ArrayList<>();
                entities.add(entity);
            } else
                throw new DbDataNotFoundException("Not Found UpdateName");

        }

        entities.stream()
                .forEach(item -> {
                    UpdateMainDTO dto = new UpdateMainDTO();
                    dto.setId(item.getId());
                    dto.setName(item.getName());
                    if (item.getModelId() == null)
                        dto.setModelName(null);
                    else {
                        ModelEntity modelEntity = repoModel.findById(item.getModelId().getId()).get();
                        dto.setModelName(modelEntity.getName());
                    }
                    if (item.getCustomId() == null) {
                        dto.setCustomNo(null);
                        dto.setCustomName(null);
                    } else {
                        UpdateCustomEntity entityCustom = repoUpdateCustom
                                .findById(item.getCustomId().getId()).orElse(null);
                        if (entityCustom != null) {
                            dto.setCustomNo(entityCustom.getCustomNo());
                            dto.setCustomName(entityCustom.getName());
                        } else {
                            dto.setCustomNo(null);
                            dto.setCustomName(null);
                        }
                    }
                    dto.setInserTime(item.getInsertTime());
                    dto.setUpdateTime(item.getUpdateTime());
                    dto.setIsDelete(item.getIsDelete());
                    dto.setNote(item.getNote());
                    listDto.add(dto);
                });
        return listDto;
    }

    @Override
    public List<UpdateListDTO> getAllupdateListAll() throws DbDataNotFoundException {

        List<UpdateListDTO> listDto = new ArrayList<>();
        List<UpdateListEntity> listEntities = repoUpdateList.findAll();
        if (listEntities == null)
            throw new DbDataNotFoundException("ModelTypeEntity Not Found Exception");

        listEntities.forEach(list -> {
            UpdateMainEntity entityMain = repoUpdateMain.findById(list.getUpdateMainId().getId()).orElse(null);

            String UpdateName = null;
            if (entityMain != null)
                UpdateName = entityMain.getName();

            UpdateListDTO dto = new UpdateListDTO();
            dto.setId(list.getId());
            dto.setUpdateMainId(entityMain.getId());
            dto.setListOrder(list.getDispOrder());
            dto.setUpdateName(UpdateName);
            dto.setTypeTag(list.getUpdateTypeId().getTag());
            dto.setTypeName(list.getUpdateTypeId().getName());
            dto.setListFileName(list.getFileName());
            dto.setListAwsKey(list.getAwsKey());
            dto.setListPathSub(list.getPathSub());
            dto.setListHashCode(list.getHashCode());
            dto.setUpdateTime(list.getUpdateTime());
            dto.setNote(list.getNote());

            listDto.add(dto);
        });
        return listDto;
    }

    @Override
    public List<UpdateCustomDTO> getUpdateCustomListAll() throws DbDataNotFoundException {
        List<UpdateCustomDTO> listDto = new ArrayList<>();
        List<UpdateCustomEntity> listEntities = repoUpdateCustom.findAll();
        if (listEntities == null)
            throw new DbDataNotFoundException("UpdateCustomEntity Not Found Exception");

        listEntities.forEach(entity -> {
            UpdateCustomDTO dto = new UpdateCustomDTO();
            dto.setId(entity.getId());
            dto.setCustomNo(entity.getCustomNo());
            dto.setName(entity.getName());
            dto.setSpecUi(entity.getSpecUi());
            dto.setDescription(entity.getDescription());
            dto.setIsDisable(entity.getIsDisable());
            listDto.add(dto);
        });
        return listDto;
    }

    @Override
    public List<UpdateCustomDTO> getUpdateCustomList(Integer customNo) throws DbDataNotFoundException {
        if (customNo == null) {
            return getUpdateCustomListAll();
        }
        List<UpdateCustomDTO> listDto = new ArrayList<>();
        UpdateCustomEntity entity = repoUpdateCustom.findByCustomNo(customNo);
        if (entity != null) {
            UpdateCustomDTO dto = new UpdateCustomDTO();
            dto.setId(entity.getId());
            dto.setCustomNo(entity.getCustomNo());
            dto.setName(entity.getName());
            dto.setSpecUi(entity.getSpecUi());
            dto.setDescription(entity.getDescription());
            dto.setIsDisable(entity.getIsDisable());
            listDto.add(dto);
        }
        return listDto;
    }

    @Override
    public List<UpdateListDTO> getAllupdateList(String UpdateName) throws DbDataNotFoundException {
        List<UpdateListDTO> listDto = new ArrayList<>();

        UpdateMainEntity entityMain = repoUpdateMain.findByName(UpdateName);
        if (entityMain == null)
            throw new DbDataNotFoundException("ModelTypeEntity Not Found Exception");

        int updateId = entityMain.getId();

        List<UpdateListEntity> listEntities = repoUpdateList.findByUpdateMainId(entityMain);
        if (listEntities == null)
            throw new DbDataNotFoundException("ModelTypeEntity Not Found Exception");

        listEntities.forEach(list -> {

            UpdateListDTO dto = new UpdateListDTO();
            dto.setId(list.getId());
            dto.setListOrder(list.getDispOrder());
            dto.setUpdateMainId(entityMain.getId());
            dto.setUpdateName(UpdateName);
            dto.setTypeTag(list.getUpdateTypeId().getTag());
            dto.setTypeName(list.getUpdateTypeId().getName());
            dto.setListFileName(list.getFileName());
            dto.setListAwsKey(list.getAwsKey());
            dto.setListPathSub(list.getPathSub());
            dto.setListHashCode(list.getHashCode());
            dto.setUpdateTime(list.getUpdateTime());
            dto.setNote(list.getNote());
            listDto.add(dto);
        });

        return listDto;
    }

    @Override
    public boolean putAllupdateList(UpdateListDTO dto) throws DbDataNotFoundException {

        UpdateMainEntity entityMain = repoUpdateMain.findByName(dto.getUpdateName());
        if (entityMain == null)
            throw new DbDataNotFoundException("UpdateMainEntity Not Found Exception");
        UpdateTypeEntity entityType = repoUpdateType.findByTag(dto.getTypeTag());
        if (entityType == null)
            throw new DbDataNotFoundException("UpdateTypeEntity Not Found Exception");

        if (dto.getId() == 0) { // insert
            UpdateListEntity saveEntity = UpdateListEntity.builder()
                    .fileName(dto.getListFileName())
                    .awsKey(dto.getListAwsKey())
                    .pathSub(dto.getListPathSub())
                    .hashCode(dto.getListHashCode())
                    .dispOrder(dto.getListOrder())
                    .updateMainId(entityMain)
                    .updateTypeId(entityType)
                    .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                    .note(dto.getNote())
                    .build();
            repoUpdateList.save(saveEntity);
        } else { /// update
            UpdateListEntity saveEntity = UpdateListEntity.builder()
                    .id(dto.getId())
                    .fileName(dto.getListFileName())
                    .awsKey(dto.getListAwsKey())
                    .pathSub(dto.getListPathSub())
                    .hashCode(dto.getListHashCode())
                    .dispOrder(dto.getListOrder())
                    .updateMainId(entityMain)
                    .updateTypeId(entityType)
                    .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                    .note(dto.getNote())
                    .build();
            repoUpdateList.save(saveEntity);
        }

        return true;
    }

    @Override
    public boolean putAllupdateMain(UpdateMainDTO dto) throws DbDataNotFoundException {

        ModelEntity modelEntity = null;
        if (dto.getModelName() != null) {
            modelEntity = repoModel.findByName(dto.getModelName());
            if (modelEntity == null)
                throw new DbDataNotFoundException("modelName Not Found Exception");
        }

        UpdateCustomEntity customEntity = null;
        if (dto.getCustomNo() != null) {
            customEntity = repoUpdateCustom.findByCustomNo(dto.getCustomNo());
            if (customEntity == null)
                throw new DbDataNotFoundException("customId Not Found Exception");
        } else {
            List<UpdateCustomEntity> customList = repoUpdateCustom.findAll();
            if (customList == null || customList.isEmpty())
                throw new DbDataNotFoundException("UpdateCustomEntity Not Found, customId required");
            customEntity = customList.get(0);
        }

        if (dto.getId() == 0) {
            UpdateMainEntity saveEntity = UpdateMainEntity.builder()
                    .name(dto.getName())
                    .modelId(modelEntity)
                    .customId(customEntity)
                    .insertTime(Timestamp.valueOf(LocalDateTime.now()))
                    .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                    .isDelete(false)
                    .note(dto.getNote())
                    .build();
            repoUpdateMain.save(saveEntity);
        } else {
            UpdateMainEntity entityMain = repoUpdateMain.findById((int) dto.getId());
            if (entityMain == null)
                throw new DbDataNotFoundException("UpdateMainEntity Not Found Exception");

            UpdateMainEntity entityMain2 = repoUpdateMain.findByName(dto.getName());
            if (entityMain2 != null) {
                // id 로 읽은 엔트리와 name 으로 읽은 엔트리가 다를 때,
                if (entityMain.getId() != entityMain2.getId()) {
                    // 서로 다른 엔트리의 이름이 같으면 에러
                    if (entityMain.getName().equals(entityMain2.getName()) == false)
                        throw new DbDataNotFoundException("Duplicate UpdateName");
                }
            }

            // throw new DbDataNotFoundException("Duplicate UpdateName");

            UpdateMainEntity saveEntity = UpdateMainEntity.builder()
                    .id(dto.getId())
                    .name(dto.getName())
                    .insertTime(Timestamp.valueOf(LocalDateTime.now()))
                    .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                    .modelId(modelEntity)
                    .customId(customEntity)
                    .isDelete(dto.getIsDelete())
                    .note(dto.getNote())
                    .build();
            repoUpdateMain.save(saveEntity);
        }
        return true;
    }

    @Override
    public List<ProdMainDTO> getProductionAll() throws DbDataNotFoundException {
        List<ProdMainDTO> listDto = new ArrayList<>();

        List<ProdMainEntity> listEntities = repoProdMain.findAll();
        if (listEntities == null)
            throw new DbDataNotFoundException("ProdMainEntity Not Found Exception");

        listEntities.forEach(list -> {
            ProdMainDTO dto = new ProdMainDTO();
            dto.setId(list.getId());
            dto.setProductionName(list.getName());
            dto.setIsFinished(list.getIsFinished());
            dto.setTargetDate(list.getTargetDate() == null ? null : Util.getLocalDateString(list.getTargetDate()));
            dto.setStartDate(list.getStartDate() == null ? null : Util.getLocalDateString(list.getStartDate()));
            dto.setCurrentDate(list.getCurDate() == null ? null : Util.getLocalDateString(list.getCurDate()));
            dto.setTotTargetQty(list.getTargetQty());
            dto.setTotTestedQty(list.getTestedQty());
            dto.setTotPassQty(list.getPassQty());
            dto.setTotFailQty(list.getFailQty());
            if (list.getModelId() == null)
                dto.setModelName(null);
            else {
                ModelEntity modelEntity = repoModel.findById(list.getModelId().getId()).get();
                dto.setModelName(modelEntity.getName());
            }
            dto.setIsDelete(list.getIsDelete());
            dto.setNote(null);
            listDto.add(dto);
        });

        return listDto;
    }

    @Override
    public List<ProdMainDTO> getProductionList(String prodName, String modelName) throws DbDataNotFoundException {
        List<ProdMainDTO> listDto = new ArrayList<>();

        List<ProdMainEntity> listEntities = repoProdMain.findAll();
        if (listEntities == null)
            throw new DbDataNotFoundException("ProdMainEntity Not Found Exception");

        listEntities.forEach(list -> {

            if (prodName != null) {
                if (prodName.equals(list.getName()) == false)
                    return;
            }

            if (modelName != null) {
                if (list.getModelId() == null)
                    return;
                ModelEntity modelEntity = repoModel.findById(list.getModelId().getId()).get();
                if (modelName.equals(modelEntity.getName()) == false)
                    return;
            }

            ProdMainDTO dto = new ProdMainDTO();
            dto.setId(list.getId());
            dto.setProductionName(list.getName());
            dto.setIsFinished(list.getIsFinished());
            dto.setTargetDate(list.getTargetDate() == null ? null : Util.getLocalDateString(list.getTargetDate()));
            dto.setStartDate(list.getStartDate() == null ? null : Util.getLocalDateString(list.getStartDate()));
            dto.setCurrentDate(list.getCurDate() == null ? null : Util.getLocalDateString(list.getCurDate()));
            dto.setTotTargetQty(list.getTargetQty());
            dto.setTotTestedQty(list.getTestedQty());
            dto.setTotPassQty(list.getPassQty());
            dto.setTotFailQty(list.getFailQty());
            if (list.getModelId() == null)
                dto.setModelName(null);
            else {
                ModelEntity modelEntity = repoModel.findById(list.getModelId().getId()).get();
                dto.setModelName(modelEntity.getName());
            }
            dto.setIsDelete(list.getIsDelete());
            dto.setNote(null);
            listDto.add(dto);
        });

        return listDto;
    }

    @Override
    public List<ProdDayDTO> getProductionDayAll() throws DbDataNotFoundException {
        List<ProdDayDTO> listDto = new ArrayList<>();

        List<ProdDayEntity> listEntities = repoProdDay.findAll();
        if (listEntities == null)
            throw new DbDataNotFoundException("ProdDayEntity Not Found Exception");

        listEntities.forEach(list -> {

            ProdMainEntity entityProdMain = repoProdMain.findById(list.getProdMainId().getId());
            if (entityProdMain == null)
                return;

            ProdDayDTO dto = new ProdDayDTO();
            dto.setId(list.getId());
            dto.setProductionName(entityProdMain.getName());
            // dto.setProductionDate(Util.getLocalDateString(list.getDate()));
            dto.setProductionDate(list.getDate() == null ? null : Util.getLocalDateString(list.getDate()));
            dto.setTotTargetQty(entityProdMain.getTargetQty());
            dto.setTotTestedQty(entityProdMain.getTestedQty());
            dto.setTotPassQty(entityProdMain.getPassQty());
            dto.setTotFailQty(entityProdMain.getFailQty());
            dto.setDayTargetQty(list.getTargetQty());
            dto.setDayTestedQty(list.getTestedQty());
            dto.setDayPassQty(list.getPassQty());
            dto.setDayFailQty(list.getFailQty());
            if (entityProdMain.getModelId() == null)
                dto.setModelName(null);
            else {
                ModelEntity modelEntity = repoModel.findById(entityProdMain.getModelId().getId()).get();
                dto.setModelName(modelEntity.getName());
            }
            dto.setIsDelete(list.getIsDelete());

            listDto.add(dto);
        });

        return listDto;
    }

    @Override
    public List<ProdDayDTO> getProductionDayList(String prodName, LocalDate prodDate) throws DbDataNotFoundException {
        List<ProdDayDTO> listDto = new ArrayList<>();

        List<ProdDayEntity> listEntities = repoProdDay.findAll();
        if (listEntities == null)
            throw new DbDataNotFoundException("ProdDayEntity Not Found Exception");

        listEntities.forEach(list -> {

            ProdMainEntity entityProdMain = repoProdMain.findById(list.getProdMainId().getId());
            if (entityProdMain == null)
                return;

            if (prodName != null) {
                if (prodName.equals(entityProdMain.getName()) == false)
                    return;
            }

            if (prodDate != null) {
                String timeProdString = Util.getLocalDateString(list.getDate());
                String timeApiString = prodDate.format(DateTimeFormatter.ISO_LOCAL_DATE);

                System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!");
                System.out.println(timeProdString);
                System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!");
                System.out.println(timeApiString);
                System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!");

                if (timeApiString.equals(timeProdString) == false)
                    return;

            }

            ProdDayDTO dto = new ProdDayDTO();
            dto.setId(list.getId());
            dto.setProductionName(entityProdMain.getName());
            // dto.setProductionDate(Util.getLocalDateString(list.getDate()));
            dto.setProductionDate(list.getDate() == null ? null : Util.getLocalDateString(list.getDate()));
            dto.setTotTargetQty(entityProdMain.getTargetQty());
            dto.setTotTestedQty(entityProdMain.getTestedQty());
            dto.setTotPassQty(entityProdMain.getPassQty());
            dto.setTotFailQty(entityProdMain.getFailQty());
            dto.setDayTargetQty(list.getTargetQty());
            dto.setDayTestedQty(list.getTestedQty());
            dto.setDayPassQty(list.getPassQty());
            dto.setDayFailQty(list.getFailQty());
            if (entityProdMain.getModelId() == null)
                dto.setModelName(null);
            else {
                ModelEntity modelEntity = repoModel.findById(entityProdMain.getModelId().getId()).get();
                dto.setModelName(modelEntity.getName());
            }
            dto.setIsDelete(list.getIsDelete());
            listDto.add(dto);
        });

        return listDto;
    }

    @Override
    public boolean putProductionInsert(ProdMainDTO dto) throws DbDataNotFoundException {

        ProdMainEntity entity = repoProdMain.findByName(dto.getProductionName());
        if (entity != null)
            throw new DbDataNotFoundException("ProdMainEntity Found Exception");

        ModelEntity modelEntity = null;
        if (dto.getModelName() != null) {
            modelEntity = repoModel.findByName(dto.getModelName());
        }

        ProdMainEntity saveEntity = ProdMainEntity.builder()
                .name(dto.getProductionName())
                .targetDate(Util.getDateFromLocalDateString(dto.getTargetDate()))
                .targetQty(dto.getTotTargetQty())
                .modelId(modelEntity)
                .isFinished(false)
                .isDelete(false)
                .build();
        repoProdMain.save(saveEntity);

        return true;
    }

    @Override
    public boolean putProductionUpdate(ProdMainDTO dto) throws DbDataNotFoundException {

        // 증복 체크
        ProdMainEntity entity = repoProdMain.findByName(dto.getProductionName());
        if (entity == null)
            throw new DbDataNotFoundException("UpdateMainEntity Not Found Exception");

        ModelEntity modelEntity = null;
        if (dto.getModelName() != null) {
            modelEntity = repoModel.findByName(dto.getModelName());
        }

        ProdMainEntity saveEntity = ProdMainEntity.builder()
                .id(entity.getId())
                .name(dto.getProductionName())
                .isFinished(dto.getIsFinished())
                .targetDate(dto.getTargetDate() == null ? null : Util.getDateFromLocalDateString(dto.getTargetDate()))
                .startDate(dto.getStartDate() == null ? null : Util.getDateFromLocalDateString(dto.getStartDate()))
                .curDate(dto.getCurrentDate() == null ? null : Util.getDateFromLocalDateString(dto.getCurrentDate()))
                .targetQty(dto.getTotTargetQty())
                .testedQty(dto.getTotTestedQty())
                .passQty(dto.getTotPassQty())
                .failQty(dto.getTotFailQty())
                .modelId(null)
                .isDelete(dto.getIsDelete())
                .build();
        repoProdMain.save(saveEntity);
        return true;
    }

    @Override
    public boolean putProductionDayInsert(ProdDayDTO dto) throws DbDataNotFoundException {

        // 존재 체크
        ProdMainEntity entityMain = repoProdMain.findByName(dto.getProductionName());
        if (entityMain == null)
            throw new DbDataNotFoundException("UpdateMainEntity Not Found Exception");

        ProdDayEntity saveEntity = ProdDayEntity.builder()
                .date(Util.getDateFromLocalDateString(dto.getProductionDate()))
                .targetQty(dto.getDayTargetQty())
                .testedQty(dto.getDayTestedQty())
                .passQty(dto.getDayPassQty())
                .failQty(dto.getDayPassQty())
                .insertTime(Timestamp.valueOf(LocalDateTime.now()))
                .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                .prodMainId(entityMain)
                .isDelete(false)
                .build();

        repoProdDay.save(saveEntity);
        return true;
    }

    @Override
    public boolean putProductionDayUpdate(ProdDayDTO dto) throws DbDataNotFoundException {

        // 존재 체크
        ProdMainEntity entityMain = repoProdMain.findByName(dto.getProductionName());
        if (entityMain == null)
            throw new DbDataNotFoundException("UpdateMainEntity Not Found Exception");

        ProdDayEntity saveEntity = ProdDayEntity.builder()
                .id(dto.getId())
                .date(Util.getDateFromLocalDateString(dto.getProductionDate()))
                .targetQty(dto.getDayTargetQty())
                .testedQty(dto.getDayTestedQty())
                .passQty(dto.getDayPassQty())
                .failQty(dto.getDayPassQty())
                .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                .prodMainId(entityMain)
                .isDelete(dto.getIsDelete())
                .build();
        repoProdDay.save(saveEntity);

        return true;
    }

    @Override
    public int putMakeSn(MakeSnDTO dto) throws DbDataNotFoundException {
        if (dto.getDate() == null || dto.getModels() == null)
            throw new DbDataNotFoundException("date or models is null");

        ModelEntity modelEntity = repoModel.findByModelTag(dto.getModels());
        if (modelEntity == null)
            throw new DbDataNotFoundException("model_tag Not Found Exception");

        MakeSnEntity entity = repoMakeSn.findByDateAndModels(dto.getDate(), dto.getModels());
        int nextCount = 1;
        if (entity != null)
            nextCount = (entity.getCount() == null ? 0 : entity.getCount()) + 1;

        MakeSnEntity saveEntity = MakeSnEntity.builder()
                .date(dto.getDate())
                .models(dto.getModels())
                .count(nextCount)
                .build();
        repoMakeSn.save(saveEntity);

        return nextCount;
    }

    @Override
    public List<DeviceR3kDTO> getDeviceR3kInfo(String hostName, String serialNo) throws DbDataNotFoundException {
        List<DeviceR3kDTO> listDto = new ArrayList<>();
        List<DeviceR3kEntity> entities = new ArrayList<>();

        if (hostName == null && serialNo == null)
            entities = repoDeviceR3k.findAll();
        else if (hostName != null && serialNo != null) {
            DeviceR3kEntity entity = repoDeviceR3k.findByHostNameAndSerialNo(hostName, serialNo);
            if (entity != null)
                entities.add(entity);
        } else if (hostName != null) {
            DeviceR3kEntity entity = repoDeviceR3k.findByHostName(hostName);
            if (entity != null)
                entities.add(entity);
        } else if (serialNo != null) {
            DeviceR3kEntity entity = repoDeviceR3k.findBySerialNo(serialNo);
            if (entity != null)
                entities.add(entity);
        }

        entities.forEach(list -> {

            DeviceR3kDTO dto = new DeviceR3kDTO();
            dto.setId(list.getId());
            dto.setHostName(list.getHostName());
            dto.setSerialNo(list.getSerialNo());
            dto.setVehicleName(list.getVehicleName());
            dto.setSerialDate(list.getSerialDate());
            dto.setCustomNo(list.getCustomNo());
            dto.setInsertDatetime(list.getInsertTime());
            dto.setUpdateDatetime(list.getUpdateTime());
            dto.setModelName(list.getModelId().getName());
            dto.setIsDelete(list.getIsDelete());
            dto.setNote(list.getNote());
            listDto.add(dto);
        });

        return listDto;
    }

    @Override
    public boolean putDeviceR3kInsert(DeviceR3kDTO dto) throws DbDataNotFoundException {

        // 증복 체크
        DeviceR3kEntity entityR3k = repoDeviceR3k.findByHostName(dto.getHostName());
        if (entityR3k != null)
            throw new DbDataNotFoundException("UpdateMainEntity Found Exception");

        ModelEntity modelEntity = null;
        if (dto.getModelName() != null) {
            modelEntity = repoModel.findByName(dto.getModelName());
        }

        TestMainEntity testMainEntity = null;
        if (dto.getTestMainId() != null) {
            testMainEntity = repoTestMain.findById(dto.getTestMainId()).get();
            if (testMainEntity == null)
                throw new DbDataNotFoundException("TestMainEntity Not Found Exception");
        }

        DeviceR3kEntity saveEntity = DeviceR3kEntity.builder()
                .hostName(dto.getHostName())
                .serialNo(dto.getSerialNo())
                .serialDate(dto.getSerialDate())
                .customNo(dto.getCustomNo())
                .note(dto.getNote())
                .insertTime(Timestamp.valueOf(LocalDateTime.now()))
                .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                .modelId(modelEntity)
                .testMainId(testMainEntity)
                .isDelete(false)
                .build();
        repoDeviceR3k.save(saveEntity);
        return true;
    }

    @Override
    public boolean putDeviceR3kUpdate(DeviceR3kDTO dto) throws DbDataNotFoundException {

        // 증복 체크
        DeviceR3kEntity entityR3k = repoDeviceR3k.findByHostName(dto.getHostName());
        if (entityR3k == null)
            throw new DbDataNotFoundException("UpdateMainEntity Not Found Exception");
        if (dto.getSerialNo() != null) {
            entityR3k = repoDeviceR3k.findBySerialNo(dto.getSerialNo());
            if (entityR3k == null)
                throw new DbDataNotFoundException("UpdateTypeEntity Not Found Exception");
        }

        ModelEntity modelEntity = null;
        if (dto.getModelName() != null) {
            modelEntity = repoModel.findByName(dto.getModelName());
        }

        TestMainEntity testMainEntity = null;
        if (dto.getTestMainId() != null) {
            testMainEntity = repoTestMain.findById(dto.getTestMainId()).get();
            if (testMainEntity == null)
                throw new DbDataNotFoundException("TestMainEntity Not Found Exception");
        }

        DeviceR3kEntity saveEntity = DeviceR3kEntity.builder()
                .id(dto.getId())
                .hostName(dto.getHostName())
                .serialNo(dto.getSerialNo())
                .vehicleName(dto.getVehicleName())
                .serialDate(dto.getSerialDate())
                .customNo(dto.getCustomNo())
                .note(dto.getNote())
                .insertTime(entityR3k.getInsertTime())
                .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                .modelId(modelEntity)
                .testMainId(testMainEntity)
                .isDelete(dto.getIsDelete())
                .note(dto.getNote())
                .build();
        repoDeviceR3k.save(saveEntity);

        return true;
    }

    @Override
    public List<TestPosDTO> getTestPosInfo(String testTag) throws DbDataNotFoundException {
        List<TestPosDTO> listDto = new ArrayList<>();
        List<TestPosEntity> entities = new ArrayList<>();

        if (testTag == null)
            entities = repoTestPos.findAll();
        else {
            TestTagEntity entity = repoTestTag.findByName(testTag);
            if (entity == null)
                throw new DbDataNotFoundException("TestTagEntity Not Found Exception");
            entities = repoTestPos.findByTestTagId(entity);
        }

        entities.forEach(list -> {
            TestPosDTO dto = new TestPosDTO();
            dto.setId(list.getId());
            dto.setTestTag(list.getTestTagId().getName());
            dto.setPosId(list.getPos());
            dto.setPosName(list.getName());
            dto.setDescription(list.getDescription());
            listDto.add(dto);
        });

        return listDto;
    }

    @Override
    public List<TestItemTypeDTO> getTestItemTypeInfo(String testTag) throws DbDataNotFoundException {
        List<TestItemTypeDTO> listDto = new ArrayList<>();
        List<TestItemTypeEntity> entities = new ArrayList<>();

        if (testTag == null)
            entities = repoTestItemType.findAll();
        else {
            TestTagEntity entity = repoTestTag.findByName(testTag);
            if (entity == null)
                throw new DbDataNotFoundException("TestItemTypeEntity Not Found Exception");
            entities = repoTestItemType.findByTestTagId(entity);
        }
        entities.forEach(list -> {
            TestItemTypeDTO dto = new TestItemTypeDTO();
            dto.setId(list.getId());
            dto.setTestTag(list.getTestTagId().getName());
            dto.setPosId(list.getPos());
            dto.setTypeName(list.getName());
            dto.setTypeLabelKo(list.getLabelKo());
            dto.setDescription(list.getDescription());
            listDto.add(dto);
        });

        return listDto;
    }

    @Override
    public List<TestItemListDTO> getTestItemListInfo(String hostName, boolean isActiveMain)
            throws DbDataNotFoundException {
        List<TestItemListDTO> listDto = new ArrayList<>();
        List<TestItemListEntity> entities = new ArrayList<>();

        List<TestMainEntity> entitiesMain = null;
        if (hostName == null)
            entitiesMain = repoTestMain.findAll();
        else {
            entitiesMain = repoTestMain.findByHostName(hostName);
            if (entitiesMain == null || entitiesMain.size() == 0)
                throw new DbDataNotFoundException("TestItemList Not Found Exception");
        }

        for (TestMainEntity testMainEntity : entitiesMain) {
            if (isActiveMain == true && testMainEntity.getIsDelete() == true)
                continue;

            entities = repoTestItemList.findByTestMainId(testMainEntity);
            entities.forEach(list -> {
                TestItemListDTO dto = new TestItemListDTO();
                dto.setId(list.getId());
                dto.setTestMainId(list.getTestMainId().getId());
                dto.setHostName(list.getTestMainId().getHostName());
                dto.setItemTypeId(list.getTestItemTypeId().getId());
                dto.setItemTypePos(list.getTestItemTypeId().getPos());
                dto.setItemTypeName(list.getTestItemTypeId().getName());
                dto.setIsPassed(list.getIsPassed());
                dto.setProcessMs(list.getProcessMs());
                dto.setInserTime(list.getInsertTime());
                dto.setUpdateTime(list.getUpdateTime());
                dto.setDescription(list.getDescription());
                listDto.add(dto);
            });
        }

        return listDto;
    }

    @Override
    public boolean putTestItemListInsert(TestItemListDTO dto) throws DbDataNotFoundException {
        /// hostname 중복체크
        TestMainEntity entityMain = repoTestMain.findById(dto.getTestMainId()).get();
        if (entityMain == null)
            throw new DbDataNotFoundException("TestMain Not Found Exception");

        TestItemTypeEntity entityType = repoTestItemType.findById(dto.getItemTypeId()).get();
        if (entityType == null)
            throw new DbDataNotFoundException("TestItemType Not Found Exception");

        TestItemListEntity saveEntity = TestItemListEntity.builder()
                .testMainId(entityMain)
                .testItemTypeId(entityType)
                .isPassed(false)
                .insertTime(Timestamp.valueOf(LocalDateTime.now()))
                .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                .build();
        repoTestItemList.save(saveEntity);
        return true;
    }

    @Override
    public boolean putTestItemListUpdate(TestItemListDTO dto) throws DbDataNotFoundException {

        TestItemListEntity entity = repoTestItemList.findById(dto.getId()).get();
        if (entity == null)
            throw new DbDataNotFoundException("TestItemList Not Found Exception");

        /// hostname 중복체크
        TestMainEntity entityMain = repoTestMain.findById(dto.getTestMainId()).get();
        if (entityMain == null)
            throw new DbDataNotFoundException("TestMain Not Found Exception");

        TestItemTypeEntity entityType = repoTestItemType.findById(dto.getItemTypeId()).get();
        if (entityType == null)
            throw new DbDataNotFoundException("TestItemType Not Found Exception");

        TestItemListEntity saveEntity = TestItemListEntity.builder()
                .id(dto.getId())
                .testMainId(entityMain)
                .testItemTypeId(entityType)
                .isPassed(dto.getIsPassed())
                .processMs(dto.getProcessMs())
                .insertTime(entity.getInsertTime())
                .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                .build();
        repoTestItemList.save(saveEntity);
        return true;
    }

    @Override
    public List<TestMainDTO> getTestMainInfo(String hostName, boolean isActiveMain) throws DbDataNotFoundException {
        List<TestMainDTO> listDto = new ArrayList<>();
        List<TestMainEntity> entities = new ArrayList<>();

        if (hostName == null)
            entities = repoTestMain.findAll();
        else {
            entities = repoTestMain.findByHostName(hostName);
            if (entities == null)
                throw new DbDataNotFoundException("TestMainEntity Not Found Exception");
        }

        entities.forEach(list -> {
            TestMainDTO dto = new TestMainDTO();

            if (isActiveMain == true && list.getIsDelete() == true)
                return;

            dto.setId(list.getId());
            dto.setHostName(list.getHostName());
            dto.setModelName(list.getModelId().getName());
            dto.setTestPosName(list.getTestPosId().getName());
            dto.setTestPosId(list.getTestPosId().getId());
            if (list.getProdDayId() == null)
                dto.setProdDayId(null);
            else
                dto.setProdDayId(list.getProdDayId().getId());
            dto.setIsPassed(list.getIsPassed());
            dto.setIsFailed(list.getIsFailed());
            dto.setInserTime(list.getInsertTime());
            dto.setUpdateTime(list.getUpdateTime());
            dto.setTestStartTime(list.getTimeStart());
            dto.setProcessMs(list.getProcessMs());
            dto.setIsDelete(list.getIsDelete());
            listDto.add(dto);
        });

        return listDto;
    }

    @Override
    public boolean putTestMainInsert(TestMainDTO dto) throws DbDataNotFoundException {
        /// hostname 중복 Insert Defense
        // List<TestMainEntity> entityTestMain =
        /// repoTestMain.findByHostName(dto.getHostName());
        // if (entityTestMain == null || entityTestMain.size() == 0)
        // throw new DbDataNotFoundException("TestMainEntity Not Found Exception");

        // hostName 중복 허용
        // 중복은 허용하지만 같은 hostname 중 1개만 is_delete 가 0 이어야 함
        // 새로운 테스트를 진행할 때, 필요

        ProdDayEntity entityDay = repoProdDay.findById(dto.getProdDayId()).get();
        TestPosEntity entityPos = repoTestPos.findById(dto.getTestPosId()).get();

        ModelEntity entityModel = repoModel.findByName(dto.getModelName());
        if (entityModel == null)
            throw new DbDataNotFoundException("model Not Found Exception");

        TestMainEntity saveEntity = TestMainEntity.builder()
                .hostName(dto.getHostName())
                .modelId(entityModel)
                .testPosId(entityPos)
                .prodDayId(entityDay)
                .isPassed(false)
                .isFailed(false)
                .insertTime(Timestamp.valueOf(LocalDateTime.now()))
                .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                .timeStart(null)
                .processMs(null)
                .isDelete(false)
                .build();
        repoTestMain.save(saveEntity);
        return true;
    }

    @Override
    public boolean putTestMainUpdate(TestMainDTO dto) throws DbDataNotFoundException {

        TestMainEntity entity = repoTestMain.findById(dto.getId())
                .orElseThrow(() -> new DbDataNotFoundException("TestMain id not found: " + dto.getId()));
        if (entity.getHostName().equals(dto.getHostName()) == false)
            throw new DbDataNotFoundException("hostname Not equl");

        ProdDayEntity entityDay = null;
        if (dto.getProdDayId() != null && dto.getProdDayId() != 0) {
            entityDay = repoProdDay.findById(dto.getProdDayId())
                    .orElseThrow(() -> new DbDataNotFoundException("ProdDay id not found: " + dto.getProdDayId()));
        }

        TestPosEntity entityPos = repoTestPos.findById(dto.getTestPosId())
                .orElseThrow(() -> new DbDataNotFoundException("TestPos id not found: " + dto.getTestPosId()));
        ModelEntity entityModel = repoModel.findByName(dto.getModelName());
        if (entityModel == null)
            throw new DbDataNotFoundException("model Not Found Exception");

        Timestamp timeStart = dto.getTestStartTime();

        TestMainEntity saveEntity = TestMainEntity.builder()
                .id(dto.getId())
                .hostName(dto.getHostName())
                .modelId(entityModel)
                .testPosId(entityPos)
                .prodDayId(entityDay)
                .isPassed(dto.getIsPassed())
                .isFailed(dto.getIsFailed())
                .insertTime(entity.getInsertTime())
                .updateTime(Timestamp.valueOf(LocalDateTime.now()))
                // .timeStart(Timestamp.valueOf(LocalDateTime.now()))
                .timeStart(timeStart.getTime() != Long.MIN_VALUE
                        ? timeStart
                        : Timestamp.valueOf(LocalDateTime.now()))
                .processMs(dto.getProcessMs())
                .isDelete(dto.getIsDelete())
                .build();
        repoTestMain.save(saveEntity);

        return true;
    }
}