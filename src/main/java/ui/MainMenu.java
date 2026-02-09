package ui;

import br.com.dio.persistence.entity.BoardColumnEntity;
import br.com.dio.persistence.entity.BoardColumnKindEnum;
import br.com.dio.persistence.entity.BoardEntity;
import service.BoardQueryService;
import service.BoardService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static br.com.dio.persistence.config.ConnectionConfig.getConnection;

public class MainMenu {
    public static void main(String[] args) throws SQLException{

            Scanner scanner = new Scanner(System.in);

            System.out.println("Benvindo ao Gerenciador de Boards");

            var option = -1;

            while(true){
                System.out.println("1 - Criar Board");
                System.out.println("2 - Selecionar um Board existente");
                System.out.println("3 - Excluir um Board");
                System.out.println("4 - Sair");
                option = scanner.nextInt();
                switch (option){
                    case 1 -> createBoard();
                    case 2 -> selectBoard();
                    case 3 -> deleteBoard();
                    case 4 -> System.exit(0);
                    default -> System.out.println("Opção inválida, informe uma opção válida do menu");
                }
            }

    }

    private static void createBoard() throws SQLException {
        Scanner scanner = new Scanner(System.in);
        var entity = new BoardEntity();
        System.out.println("Informe o nome do board:");
        entity.setName(scanner.next());

        System.out.println("Seu Board Terá coluna além das 3 padrões? se sim informe quantas, senão digite '0':");
        var additionalColumns = scanner.nextInt();

        List< BoardColumnEntity> columns = new ArrayList<>();

        System.out.println("Informe o nome da coluna inicial dop seu board:");
        var initialColumnName = scanner.next();

        var initialColumn =  createColumn(initialColumnName, BoardColumnKindEnum.INITIAL, 0);
        columns.add(initialColumn);

        for (int i = 0; i < additionalColumns; i++) {
            System.out.println("Informe o nome da coluna adicional " + (i+1) + ":");
            var pendingColumnName = scanner.next();
            var pendingColumn = createColumn(pendingColumnName,BoardColumnKindEnum.PENDING, i+1);
            columns.add(pendingColumn);

        }
            System.out.println("Informe o nome da ultima coluna :");
            var finalColumnName = scanner.next();
            var finalColumn = createColumn(finalColumnName,BoardColumnKindEnum.FINAL, additionalColumns+1);
            columns.add(finalColumn);

        System.out.println("Informe o nome da coluna de cancelamento do board :");
        var cancelColumnName = scanner.next();
        var cancelColumn = createColumn(cancelColumnName,BoardColumnKindEnum.FINAL, additionalColumns+1);
        columns.add(cancelColumn);

        entity.setBoardColumns(columns);
        try(var connection = getConnection()){
            var service = new BoardService(connection);
            service.insert(entity);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private static void selectBoard() throws SQLException{

        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o id do board que deseja selecionar:");
        var id = scanner.nextLong();
        try(var connection = getConnection()){
            var queryService = new BoardQueryService(connection);
            var optional = queryService.findById(id);

            optional.ifPresentOrElse(
                    b -> new BoardMenu(b).execute(),
                    () ->System.out.printf("O board %s não foi encontrado!!\n", id));

        }


    }

    private static void deleteBoard() throws SQLException{
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o id do board que deseja excluir:");
        var id = scanner.nextLong();
        try(var connection = getConnection()){
            var service = new BoardService(connection);
            if(service.delete(id)){
                System.out.printf("O board %s foi excluido com sucessso\n", id);
            }else{
                System.out.printf("O board %s não foi encontrado!!\n", id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static BoardColumnEntity createColumn(final String name, final BoardColumnKindEnum kind, final int order){
        var boardColumn = new BoardColumnEntity();
        boardColumn.setName(name);
        boardColumn.setKind(kind);
        boardColumn.setOrder(order);
        return boardColumn;
    }

}