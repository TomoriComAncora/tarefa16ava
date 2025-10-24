package com.lucas.tarefa;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

public class Main {
  public static void main(String[] args)
      throws NoSuchFieldException,
          NoSuchMethodException,
          InvocationTargetException,
          InstantiationException,
          IllegalAccessException {

    Lista lista = new Lista("Teste");
    System.out.println("1. Estado inicial: " + lista.getLista());

    Class<?> classeLista = lista.getClass();

    Field campoItem = classeLista.getDeclaredField("itens");
    campoItem.setAccessible(true);

    Class<?> classeArryList = ArrayList.class;
    Constructor<?> constructorArrayList = classeArryList.getDeclaredConstructor();

    Object instanciarLista = constructorArrayList.newInstance();

    campoItem.set(lista, instanciarLista);
    System.out.println("2. Após instanciar a lista: " + lista.getLista());

    Method methodAdd = classeArryList.getMethod("add", Object.class);

    methodAdd.invoke(instanciarLista, "Notebook");
    methodAdd.invoke(instanciarLista, "Carregador");
    methodAdd.invoke(instanciarLista, "Monitor");
    methodAdd.invoke(instanciarLista, "Teclado");

    System.out.println("3. Após adicionar itens à lista: " + lista.getLista());

    Method methodInterator = classeArryList.getMethod("iterator");
    Object interatorObject = methodInterator.invoke(instanciarLista);

    Class<?> interfaceInterator = Iterator.class;
    Method methodHasNext = interfaceInterator.getMethod("hasNext");
    Method methodNext = interfaceInterator.getMethod("next");

    System.out.println("4. Iterando a lista via reflection:");
    while ((Boolean) methodHasNext.invoke(interatorObject)) {
      Object elemento = methodNext.invoke(interatorObject);
      System.out.println(" - Item: " + elemento);
    }
  }
}
