module jmp.cloud.service.impl {
    requires jmp.service.api;
    requires jmp.dto;

    exports com.epam.jmp.service.impl.impl;

    provides com.epam.jmp.service.api.service.Service
            with com.epam.jmp.service.impl.impl.ServiceImpl;
}
