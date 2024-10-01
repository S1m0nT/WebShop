package com.webshop.model.item;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

    public class ItemServiceImpl implements ItemService {

        private ItemDAO itemDAO;

        public ItemServiceImpl( ItemDAO itemDAO ) {
            this.itemDAO = itemDAO;
        }

        @Override
        public List< Item > getAllItems( ) throws SQLException {
            return itemDAO.getAllItems( );
        }

        @Override
        public void addItem( Item item ) throws SQLException {
            itemDAO.insertItem( item );

        }
    }