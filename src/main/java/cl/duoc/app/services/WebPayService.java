package cl.duoc.app.services;



import cl.duoc.app.model.dto.VentaDTO;

import cl.duoc.app.model.entities.VentaEntity;

import cl.duoc.app.model.repositories.VentaRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;



@Service

public class WebPayService {



    @Autowired

    VentaRepository ventaRepository;



    public VentaDTO initTransaction(VentaDTO ventaDto){



        VentaEntity ventaEntity = new VentaEntity();

        ventaEntity.setBuyOrder(ventaDto.getBuyOrder());

        ventaEntity.setSessionId(ventaDto.getSessionId());

        ventaEntity.setAmount(ventaDto.getAmount());

        ventaEntity.setReturnUrl(ventaDto.getReturnUrl());

        ventaEntity.setToken(ventaDto.getToken());

        ventaEntity.setUrl(ventaDto.getUrl());



        VentaEntity ventaEntityNew = ventaRepository.save(ventaEntity);



        return ventaDto;

    }



}

